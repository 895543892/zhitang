package com.zkcarl.zhitang.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path

/**
 * Per-composition scratch for the dashboard chart Canvas hot path.
 *
 * Animated pan/zoom redraws every frame; allocating Path/ChartLineRun/lists
 * there shows up as jank. Hold one of these in `remember` and rewind/reset.
 */
internal class ChartCanvasScratch {
    val path = Path()
    val demotedPath = Path()
    val peerPath = Path()
    val rawPath = Path()
    val autoPath = Path()
    val fillPath = Path()
    val predictionBandPath = Path()
    val predictionLinePath = Path()
    val peerPredictionPath = Path()
    val insulinFillPath = Path()
    val insulinEdgePath = Path()
    val insulinDosePath = Path()
    val insulinSeparateFillPath = Path()
    val insulinSeparateStrokePath = Path()
    val trianglePath = Path()

    val pathMeasure = android.graphics.PathMeasure()
    val posStart = FloatArray(2)
    val posEnd = FloatArray(2)
    val fillColors = mutableListOf<Color>()

    val mainRun = ChartLineRun()
    val demotedRun = ChartLineRun()
    val peerRun = ChartLineRun()
    val laneRun = ChartLineRun()

    val lineSamples = ArrayList<Offset>(64)
    val upperSamples = ArrayList<Offset>(64)
    val lowerSamples = ArrayList<Offset>(64)
    val peerSamples = ArrayList<Offset>(64)

    val insulinEdges = ArrayList<Pair<Path, androidx.compose.ui.graphics.Brush>>(8)
}
