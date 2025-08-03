export function formatDate(dateStr: string): string {
    const d = new Date(dateStr)
    return d.toLocaleDateString()
}
