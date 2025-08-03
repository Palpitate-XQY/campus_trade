import {ref} from "vue";


export function useRequest<T,P = any>(
    apiFn:(params?: P)=>Promise<T>,
    options?:{
        immediate?: boolean
        defaultParams?: P
        onSuccess?:(data: T)=>void
        onError?:(err: any)=>void
    }
){
    const loading = ref(false)
    const error = ref<string|null>(null)
    const data = ref<T|null>(null)

    const run = async (params?:P)=>{
        loading.value=true
        error.value=null

        try{
            const res = await apiFn(params ??options?.defaultParams)
            data.value = res
            options?.onSuccess?.(res)
        }catch (err: any){
            error.value= err?.message||'请求失败'
            options?.onError?.(err)
        }finally {
            loading.value=false
        }

    }
    if(options?.immediate!==false){
        run()
    }

    return{
        loading,
        error,
        data,
        run,
    }

}