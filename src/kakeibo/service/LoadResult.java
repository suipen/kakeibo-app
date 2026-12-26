package kakeibo.service;

/**
 * 読み込みの結果。
 *
 * @param loadedCount  読み込めた収支明細の件数（予算行は含まない）
 * @param skippedCount 形式が正しくなく読み飛ばした行数（予算行を含む）
 */
public record LoadResult(int loadedCount, int skippedCount) {
}
