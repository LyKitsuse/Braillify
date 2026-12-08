package com.example.braillify.machineLearningModels

import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import kotlin.math.hypot



class mL_kNN {

    data class Neighbor(val distance: Float, val label: String)

    fun kNN(epsilon: Offset, pointsRef: List<List<Offset>>): String {
        val k = 5;
        val labels = listOf("a","b","c","d","e","f");

        val distances = mutableListOf<Neighbor>()

        for ((index, dotGroup) in pointsRef.withIndex()){
            val currentLabel = labels[index]

            for(dotRef in dotGroup){
                val dist = euclideanDistance(dotRef.x, dotRef.y, epsilon.x, epsilon.y);
                distances.add(Neighbor(dist, currentLabel))
            }
        }

        // Sorts from least to most, tied among this is the label
        val sortedDist = distances.sortedBy { it.distance }

        // Cuts the list to k Value then goes to voting Fun
        val predictedLabel = votingForLabel(sortedDist.take(k));

        return predictedLabel;
    }

    fun euclideanDistance(X: Float, Y: Float, Xk: Float, Yk: Float): Float {
        return hypot(Xk-X, Yk-Y);
    }

    fun votingForLabel(vals: List<Neighbor>): String {
        return vals.groupingBy { it.label }
            .eachCount()
            .maxByOrNull { it.value }
            ?.key ?: "unknown"
    }
}

//def knn_predict(training_data, training_labels, test_point, k):
//    distances = []
//    for i in range(len(training_data)):
//        dist = euclidean_distance(test_point, training_data[i])
//        distances.append((dist, training_labels[i]))
//    distances.sort(key=lambda x: x[0])
//    k_nearest_labels = [label for _, label in distances[:k]]
//    return Counter(k_nearest_labels).most_common(1)[0][0]