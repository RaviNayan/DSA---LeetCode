/**
 * @param {number[]} score
 * @return {string[]}
 */
var findRelativeRanks = function (score) {
    const n = score.length;
    const indices = Array.from({ length: n }, (_, i) => i);
    const ans = new Array(n);

    indices.sort((a, b) => score[b] - score[a]);

    for (let i = 0; i < n; i++) {
        if (i === 0) ans[indices[i]] = "Gold Medal";
        else if (i === 1) ans[indices[i]] = "Silver Medal";
        else if (i === 2) ans[indices[i]] = "Bronze Medal";
        else ans[indices[i]] = `${i + 1}`;
    }

    return ans;
};