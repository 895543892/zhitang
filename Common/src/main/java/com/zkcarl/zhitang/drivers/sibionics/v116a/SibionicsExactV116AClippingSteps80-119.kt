@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a

internal fun ClippingfilterStep80(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2560 -> {
            f.fVar42 = f32(2.5)
            2559
        }
        2561 -> {
            f.fVar66 = f32(readF32(f.pjVar4))
            2560
        }
        2562 -> {
            if ((b(((b((readI32(f.param_1.plus(0x18c))) == (1))) != 0) && ((b((f.fVar61) == (0.0))) != 0))) != 0) 2561 else 2558
        }
        2563 -> {
            if ((b(((b(((b(((b((DAT_0012f050) <= (f.dVar28))) != 0) || ((b((f.fVar61) != (0.0))) != 0))) != 0) || ((b((f.dVar75) <= (DAT_0012f070))) != 0))) != 0) || ((b(((b((60.0) <= (f.fVar48))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (2.3))) != 0))) != 0))) != 0) 2562 else 2557
        }
        2564 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 2.5, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2563
        }
        2565 -> {
            f.dVar28 = f.dVar75
            2564
        }
        2566 -> {
            if ((b(((b(((b((f.fVar63) <= (10.0))) != 0) && ((b((readF32(f.param_1.plus(0x1c4))) <= (0.5))) != 0))) != 0) || ((b((2.8) <= (f.dVar75))) != 0))) != 0) 2552 else 2565
        }
        2567 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.5, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2541
        }
        2568 -> {
            if ((b(((b(((b(((b((f.fVar48) <= (54.0))) != 0) || ((b(((b((1.5) <= (f.fVar47))) != 0) && ((b((11.0) <= (f.fVar72))) != 0))) != 0))) != 0) || ((b(((b((7.5) <= (f.fVar63))) != 0) && ((b((DAT_0012f178) <= (f32((f.fVar64) - (f.fVar44))))) != 0))) != 0))) != 0) || ((b(((b((2.0) <= (f.fVar35))) != 0) || ((b((9.0) <= (f32((f.fVar72) - (f.fVar42))))) != 0))) != 0))) != 0) 2566 else 2567
        }
        2569 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.9, 0.6, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2541
        }
        2570 -> {
            if ((b(((b(((b(((b((0.25) <= (f.fVar32))) != 0) || ((b((f.fVar48) <= (60.0))) != 0))) != 0) || ((b((1.0) <= (f.fVar47))) != 0))) != 0) || ((b((7.8) <= (f.dVar36))) != 0))) != 0) 2568 else 2569
        }
        2571 -> {
            260
        }
        2572 -> {
            f.fVar81 = f32(4.5)
            2571
        }
        2573 -> {
            f.fVar67 = f32(0.55)
            2572
        }
        2574 -> {
            if ((b(((b(((b((f.fVar84) < (DAT_0012ef70))) != 0) && ((b((f32((f.fVar72) - (f.fVar42))) < (6.0))) != 0))) != 0) && ((b(((b((f.fVar67) < (DAT_0012ef70))) != 0) && ((b((72.0) < (f.fVar48))) != 0))) != 0))) != 0) 2573 else 2570
        }
        2575 -> {
            if ((b((0x35f) < (f.param_14))) != 0) 2574 else 2540
        }
        2576 -> {
            f.fVar77 = f32(3.2)
            300
        }
        2577 -> {
            f.fVar67 = f32(1.1)
            2576
        }
        2578 -> {
            f.fVar77 = f32(3.9)
            300
        }
        2579 -> {
            f.fVar67 = f32(0.55)
            2578
        }
        2580 -> {
            if ((b(((b(((b((1.0) <= (f.fVar84))) != 0) || ((b((DAT_0012ef70) <= (f.fVar67))) != 0))) != 0) || ((b((7.5) <= (f.fVar63))) != 0))) != 0) 2577 else 2579
        }
        2581 -> {
            352
        }
        2582 -> {
            f.param_5 = f32(f.auVar60)
            2581
        }
        2583 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2582
        }
        2584 -> {
            f.fVar67 = f32(2.5)
            2583
        }
        2585 -> {
            299
        }
        2586 -> {
            if ((b(((b((f.dVar45) < (0.3))) != 0) && ((b(((b((f.dVar39) < (7.8))) != 0) || ((b((f.dVar49) <= (-(0.3)))) != 0))) != 0))) != 0) 2585 else 2584
        }
        2587 -> {
            f.fVar67 = f32(3.0)
            2583
        }
        2588 -> {
            if ((b(((b((0.3) <= (f.dVar45))) != 0) || ((b((f.dVar49) <= (-(0.3)))) != 0))) != 0) 2586 else 299
        }
        2589 -> {
            f.auVar60 = f32(f.param_5)
            2588
        }
        2590 -> {
            352
        }
        2591 -> {
            301
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep81(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2592 -> {
            281
        }
        2593 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            2592
        }
        2594 -> {
            if ((b(((b(((b((4.3) <= (f.dVar75))) != 0) || ((b((f.dVar75) <= (DAT_0012f030))) != 0))) != 0) || ((run { run { f.dVar28 = DAT_0012f050; DAT_0012f050 }; run { f.dVar29 = DAT_0012f030; DAT_0012f030 }; b((readF32(f.param_1.plus(0x298))) <= (DAT_0012f030)) }) != 0))) != 0) 2593 else 2591
        }
        2595 -> {
            if ((b((f.fVar66) == (0.0))) != 0) 2594 else 2590
        }
        2596 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.0, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2595
        }
        2597 -> {
            if ((b(((b(((b((f.fVar48) < (48.0))) != 0) && ((b((f.fVar63) < (8.5))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x1c4))) < (0.5))) != 0))) != 0) 2596 else 2589
        }
        2598 -> {
            324
        }
        2599 -> {
            f.fVar62 = f32(3.0)
            2598
        }
        2600 -> {
            f.fVar67 = f32(1.2)
            2599
        }
        2601 -> {
            f.fVar62 = f32(2.5)
            2598
        }
        2602 -> {
            f.fVar67 = f32(1.2)
            2601
        }
        2603 -> {
            if ((b((f.fVar63) <= (8.5))) != 0) 2600 else 2602
        }
        2604 -> {
            297
        }
        2605 -> {
            if ((b(((b(((b((48.0) < (f.fVar48))) != 0) && ((b((f.fVar63) < (7.5))) != 0))) != 0) && ((b((f.fVar93) < (7.5))) != 0))) != 0) 2604 else 2603
        }
        2606 -> {
            f.fVar62 = f32(3.9)
            2598
        }
        2607 -> {
            f.fVar67 = f32(0.9)
            298
        }
        2608 -> {
            if ((b(((b((f.fVar48) <= (54.0))) != 0) || ((b((f.dVar49) <= (-(0.35)))) != 0))) != 0) 2605 else 2607
        }
        2609 -> {
            f.fVar62 = f32(4.5)
            2598
        }
        2610 -> {
            f.fVar67 = f32(0.55)
            2609
        }
        2611 -> {
            if ((b(((b((DAT_0012ef70) <= (f.fVar84))) != 0) || ((b(((b((DAT_0012ef70) <= (f.fVar67))) != 0) || ((b((f.fVar48) <= (66.0))) != 0))) != 0))) != 0) 2608 else 2610
        }
        2612 -> {
            if ((b(((b((f.fVar84) <= (1.0))) != 0) && ((b((f.fVar67) <= (1.0))) != 0))) != 0) 2611 else 2597
        }
        2613 -> {
            if ((b((2.0) < (f.fVar42))) != 0) 2612 else 2580
        }
        2614 -> {
            if ((b((3.0) < (f.fVar42))) != 0) 2575 else 2613
        }
        2615 -> {
            f.fVar62 = f32(3.0)
            2614
        }
        2616 -> {
            324
        }
        2617 -> {
            f.fVar62 = f32(4.2)
            2616
        }
        2618 -> {
            f.fVar67 = f32(0.55)
            294
        }
        2619 -> {
            f.fVar62 = f32(4.7)
            2616
        }
        2620 -> {
            f.fVar67 = f32(0.5)
            2619
        }
        2621 -> {
            295
        }
        2622 -> {
            if ((b(((b((f.fVar71) < (4.5))) != 0) && ((b((f.dVar49) < (DAT_0012f1f8))) != 0))) != 0) 2621 else 2620
        }
        2623 -> {
            294
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep82(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2624 -> {
            f.fVar67 = f32(0.5)
            2623
        }
        2625 -> {
            if ((b(((b((9.0) < (f.fVar72))) != 0) && ((b((6.5) < (f.fVar63))) != 0))) != 0) 2624 else 2620
        }
        2626 -> {
            if ((b((f.fVar71) < (4.5))) != 0) 295 else 2620
        }
        2627 -> {
            if ((b((f.dVar45) <= (0.3))) != 0) 2622 else 2626
        }
        2628 -> {
            if ((b((108.0) < (f.fVar48))) != 0) 2618 else 2627
        }
        2629 -> {
            352
        }
        2630 -> {
            f.fVar66 = f32(f32(f.dVar28))
            2629
        }
        2631 -> {
            writeF32(f.param_1.plus(400), f32(f32(f.dVar28)))
            2630
        }
        2632 -> {
            f.dVar28 = ((3.3) - (f.dVar75))
            293
        }
        2633 -> {
            if ((b((f.dVar75) <= (f.dVar29))) != 0) 2632 else 293
        }
        2634 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2633
        }
        2635 -> {
            f.dVar28 = ((((3.3) - (f.dVar75))) * (DAT_0012ef38))
            2634
        }
        2636 -> {
            264
        }
        2637 -> {
            352
        }
        2638 -> {
            if ((b((f.fVar42) < (f32((f.fVar66) + (f.param_4))))) != 0) 2637 else 2636
        }
        2639 -> {
            f.fVar42 = f32(3.0)
            292
        }
        2640 -> {
            f.fVar66 = f32(readF32(f.pjVar4))
            2639
        }
        2641 -> {
            if ((b(((b((readI32(f.param_1.plus(0x18c))) == (1))) != 0) && ((b((f.fVar61) == (0.0))) != 0))) != 0) 2640 else 2636
        }
        2642 -> {
            if ((b(((b(((b((f.dVar75) <= (DAT_0012f030))) != 0) || ((b((DAT_0012f048) <= (f.dVar75))) != 0))) != 0) || ((b(((b((f.fVar61) != (0.0))) != 0) || ((b(((b((f.fVar76) <= (f.dVar28))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (DAT_0012f030))) != 0))) != 0))) != 0))) != 0) 2641 else 2635
        }
        2643 -> {
            f.dVar29 = DAT_0012f050
            2642
        }
        2644 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.0, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2643
        }
        2645 -> {
            f.dVar28 = DAT_0012ef70
            2644
        }
        2646 -> {
            352
        }
        2647 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, f.fVar32, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2646
        }
        2648 -> {
            f.fVar67 = f32(f.fVar71)
            2647
        }
        2649 -> {
            f.fVar32 = f32(0.9)
            2648
        }
        2650 -> {
            352
        }
        2651 -> {
            f.fVar66 = f32(0.0)
            2650
        }
        2652 -> {
            writeF32(f.pjVar4, f32(0.0))
            2651
        }
        2653 -> {
            if ((b(((b(((b((readI32(f.param_1.plus(0x18c))) != (1))) != 0) || ((b((f32((readF32(f.pjVar4)) + (f.param_4))) <= (DAT_0012f030))) != 0))) != 0) || ((run { run { f.fVar66 = f32(readF32(f.pjVar4)); f32(readF32(f.pjVar4)) }; b((readF32(f.param_1.plus(0x298))) <= (3.0)) }) != 0))) != 0) 2652 else 2650
        }
        2654 -> {
            writeF32(f.param_1.plus(400), f32(f.fVar66))
            2650
        }
        2655 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2654
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep83(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2656 -> {
            f.fVar66 = f32(f32(((ARR_0012f2d8[b((DAT_0012f050) < (f.dVar75))]) * (((3.0) - (f.fVar71))))))
            2655
        }
        2657 -> {
            if ((b(((b(((b((4.5) <= (f.fVar71))) != 0) || ((b(((b((f.dVar75) <= (DAT_0012f030))) != 0) || ((b((f.dVar38) <= (1.2))) != 0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.0))) != 0))) != 0) 2653 else 2656
        }
        2658 -> {
            if ((b(((b((3.9) <= (f.dVar75))) != 0) || ((b((7.0) <= (f.fVar93))) != 0))) != 0) 2657 else 2649
        }
        2659 -> {
            f.fVar32 = f32(1.5)
            2647
        }
        2660 -> {
            f.fVar67 = f32(3.5)
            2659
        }
        2661 -> {
            f.fVar67 = f32(4.2)
            2659
        }
        2662 -> {
            if ((b(((b(((b((f.dVar75) <= (DAT_0012f050))) != 0) || ((b((1.0) <= (f.fVar47))) != 0))) != 0) || ((b(((b((5.0) <= (f.fVar80))) != 0) || ((b((f.fVar91) <= (6.5))) != 0))) != 0))) != 0) 2660 else 2661
        }
        2663 -> {
            if ((b((DAT_0012ee90) <= (f.fVar35))) != 0) 2658 else 2662
        }
        2664 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar71, 0.9, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2646
        }
        2665 -> {
            if ((b(((b((f.param_14) < (0x6c1))) != 0) || ((b(((b(((b((f.fVar71) <= (3.5))) != 0) || ((b((DAT_0012f098) <= (f.dVar75))) != 0))) != 0) || ((b((1.0) <= (f.fVar47))) != 0))) != 0))) != 0) 2663 else 2664
        }
        2666 -> {
            if ((b(((b((32.0) <= (f.fVar48))) != 0) || ((b((f.fVar67) <= (DAT_0012ef70))) != 0))) != 0) 2665 else 2645
        }
        2667 -> {
            f.dVar28 = ((((2.5) - (f.dVar75))) * (f.dVar29))
            293
        }
        2668 -> {
            f.dVar29 = f.dVar28
            2667
        }
        2669 -> {
            if ((b((f.dVar75) <= (2.8))) != 0) 2668 else 2667
        }
        2670 -> {
            f.dVar29 = 0.5
            2669
        }
        2671 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2670
        }
        2672 -> {
            352
        }
        2673 -> {
            264
        }
        2674 -> {
            if ((b(((b(((b((readI32(f.param_1.plus(0x18c))) != (1))) != 0) || ((b((f.fVar61) != (0.0))) != 0))) != 0) || ((run { run { f.fVar66 = f32(readF32(f.pjVar4)); f32(readF32(f.pjVar4)) }; b((f32((readF32(f.pjVar4)) + (f.param_4))) <= (f.fVar32)) }) != 0))) != 0) 2673 else 2672
        }
        2675 -> {
            if ((b(((b(((b(((b((f.dVar75) <= (DAT_0012f070))) != 0) || ((b((3.5) <= (f.fVar71))) != 0))) != 0) || ((b((f.fVar61) != (0.0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (2.3))) != 0))) != 0) 2674 else 2671
        }
        2676 -> {
            f.dVar28 = DAT_0012ee70
            2675
        }
        2677 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2676
        }
        2678 -> {
            f.fVar67 = f32(2.5)
            2677
        }
        2679 -> {
            if ((b(((f.bVar16) != 0) || ((b((f.bVar12) != (f.bVar13))) != 0))) != 0) 2678 else 2677
        }
        2680 -> {
            f.fVar67 = f32(3.5)
            2679
        }
        2681 -> {
            f.fVar32 = f32(2.5)
            2680
        }
        2682 -> {
            f.bVar13 = b((0) != 0)
            2681
        }
        2683 -> {
            f.bVar16 = b((b((f.fVar71) == (3.5))) != 0)
            2682
        }
        2684 -> {
            f.bVar12 = b((b((f.fVar71) < (3.5))) != 0)
            2683
        }
        2685 -> {
            if ((b(!((b((f.fVar71).isNaN())) != 0))) != 0) 2684 else 2681
        }
        2686 -> {
            f.bVar13 = b((1) != 0)
            2685
        }
        2687 -> {
            f.bVar16 = b((0) != 0)
            2686
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep84(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2688 -> {
            f.bVar12 = b((0) != 0)
            2687
        }
        2689 -> {
            if ((b((48.0) < (f.fVar48))) != 0) 2688 else 2681
        }
        2690 -> {
            f.bVar13 = b((0) != 0)
            2689
        }
        2691 -> {
            f.bVar16 = b((1) != 0)
            2690
        }
        2692 -> {
            f.bVar12 = b((0) != 0)
            2691
        }
        2693 -> {
            if ((b(((b(((b((72.0) <= (f.fVar48))) != 0) || ((b((readF32(f.param_1.plus(0x1c4))) <= (0.5))) != 0))) != 0) || ((b((f.fVar67) <= (0.6))) != 0))) != 0) 2666 else 2692
        }
        2694 -> {
            260
        }
        2695 -> {
            f.fVar81 = f32(4.2)
            2694
        }
        2696 -> {
            f.fVar67 = f32(0.65)
            2695
        }
        2697 -> {
            if ((b(((b(((b(((b((DAT_0012f060) < (f.dVar75))) != 0) && ((b((3.3) < (f.dVar51))) != 0))) != 0) && ((b((3.3) < (f.dVar82))) != 0))) != 0) && ((b(((b((3.3) < (f.dVar89))) != 0) && ((b((54.0) < (f.fVar48))) != 0))) != 0))) != 0) 2696 else 2693
        }
        2698 -> {
            if ((b(((b(((b((1.0) <= (f.fVar84))) != 0) || ((b((1.0) <= (f.fVar67))) != 0))) != 0) || ((b(((b((f.fVar48) <= (72.0))) != 0) || ((b((5.8) <= (f32((f.fVar72) - (f.fVar42))))) != 0))) != 0))) != 0) 2697 else 2628
        }
        2699 -> {
            300
        }
        2700 -> {
            f.fVar77 = f32(3.0)
            2699
        }
        2701 -> {
            f.fVar67 = f32(1.0)
            290
        }
        2702 -> {
            f.fVar77 = f32(3.5)
            2699
        }
        2703 -> {
            f.fVar67 = f32(1.0)
            291
        }
        2704 -> {
            if ((b(((b(((b((11.5) <= (f.fVar72))) != 0) || ((b((f.fVar48) <= (54.0))) != 0))) != 0) || ((b(((b((7.5) <= (f.fVar63))) != 0) || ((b((1.2) <= (f.dVar38))) != 0))) != 0))) != 0) 2701 else 2703
        }
        2705 -> {
            if ((b(!((f.bVar16) != 0))) != 0) 2704 else 2698
        }
        2706 -> {
            if ((b((4.0) < (f.fVar42))) != 0) 2705 else 2615
        }
        2707 -> {
            if ((b((f.fVar42) <= (4.5))) != 0) 2706 else 2523
        }
        2708 -> {
            352
        }
        2709 -> {
            303
        }
        2710 -> {
            f.bVar16 = b((b((f.fVar34) < (f.fVar42))) != 0)
            2709
        }
        2711 -> {
            f.bVar13 = b((b((f.fVar34) == (f.fVar42))) != 0)
            2710
        }
        2712 -> {
            f.bVar12 = b((b(((b((f.fVar34).isNaN())) != 0) || ((b((f.fVar42).isNaN())) != 0))) != 0)
            2711
        }
        2713 -> {
            f.fVar34 = f32(f32((f.fVar66) + (f.param_4)))
            2712
        }
        2714 -> {
            f.fVar42 = f32(3.0)
            289
        }
        2715 -> {
            f.fVar66 = f32(readF32(f.pjVar4))
            2714
        }
        2716 -> {
            if ((b((readI32(f.param_1.plus(0x18c))) == (1))) != 0) 2715 else 2708
        }
        2717 -> {
            f.fVar66 = f32(f.fVar61)
            2716
        }
        2718 -> {
            writeF32(f.param_1.plus(400), f32(f.fVar66))
            2708
        }
        2719 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2718
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep85(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2720 -> {
            f.fVar66 = f32(f32(((((3.3) - (f.dVar28))) * (f.dVar29))))
            2719
        }
        2721 -> {
            f.dVar29 = DAT_0012ee70
            2720
        }
        2722 -> {
            if ((b((f.dVar28) <= (DAT_0012f050))) != 0) 2721 else 2720
        }
        2723 -> {
            f.dVar29 = 0.5
            2722
        }
        2724 -> {
            if ((b(((b(((b(((b((f.fVar61) != (0.0))) != 0) || ((b((4.3) <= (f.dVar28))) != 0))) != 0) || ((b((f.dVar28) <= (DAT_0012f030))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.0))) != 0))) != 0) 2717 else 2723
        }
        2725 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.0, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2724
        }
        2726 -> {
            f.dVar28 = f.dVar75
            2725
        }
        2727 -> {
            336
        }
        2728 -> {
            f.fVar77 = f32(4.7)
            2727
        }
        2729 -> {
            f.fVar67 = f32(0.5)
            2728
        }
        2730 -> {
            f.fVar77 = f32(3.7)
            2727
        }
        2731 -> {
            f.fVar67 = f32(0.65)
            2730
        }
        2732 -> {
            if ((b(((b((f.fVar25) <= (9.0))) != 0) || ((b((f.fVar63) <= (6.0))) != 0))) != 0) 2729 else 2731
        }
        2733 -> {
            f.auVar53 = f32(f.param_5)
            2732
        }
        2734 -> {
            if ((b(((b(((b((f.fVar84) < (1.5))) != 0) && ((b((f.fVar67) < (DAT_0012ee80))) != 0))) != 0) && ((b(((b((54.0) < (f.fVar48))) != 0) && ((b((f.fVar63) < (8.5))) != 0))) != 0))) != 0) 2733 else 2726
        }
        2735 -> {
            260
        }
        2736 -> {
            f.fVar67 = f32(0.5)
            2735
        }
        2737 -> {
            f.fVar81 = f32(4.8)
            288
        }
        2738 -> {
            336
        }
        2739 -> {
            f.auVar53 = f32(f.param_5)
            2738
        }
        2740 -> {
            f.fVar67 = f32(0.8)
            287
        }
        2741 -> {
            f.fVar77 = f32(4.2)
            2740
        }
        2742 -> {
            if ((b(((b(((b((0.5) <= (f.fVar43))) != 0) || ((b((0.5) <= (f.fVar90))) != 0))) != 0) || ((run { run { f.fVar77 = f32(f.fVar71); f32(f.fVar71) }; b((0.5) <= (f.fVar73)) }) != 0))) != 0) 2741 else 2740
        }
        2743 -> {
            if ((b(((b(((b(((b((DAT_0012ef70) <= (f.fVar32))) != 0) || ((b((6.0) <= (f32((f.fVar72) - (f.fVar42))))) != 0))) != 0) || ((b((1.0) <= (f.fVar67))) != 0))) != 0) || ((b((f.fVar48) <= (72.0))) != 0))) != 0) 2742 else 2737
        }
        2744 -> {
            if ((f.bVar16) != 0) 2743 else 2734
        }
        2745 -> {
            if ((b((DAT_0012f150) < (f.dVar30))) != 0) 2744 else 2707
        }
        2746 -> {
            352
        }
        2747 -> {
            286
        }
        2748 -> {
            f.dVar30 = ((5.5) - (f.dVar30))
            2747
        }
        2749 -> {
            if ((b((((f.dVar30) + (-(5.5)))) < (0.6))) != 0) 2748 else 2746
        }
        2750 -> {
            230
        }
        2751 -> {
            f.dVar30 = ((f.dVar30) * (0.5))
            2750
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep86(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2752 -> {
            f.dVar30 = ((DAT_0012f150) - (f.dVar30))
            286
        }
        2753 -> {
            if ((b((((f.dVar30) + (DAT_0012f158))) < (0.6))) != 0) 2752 else 2746
        }
        2754 -> {
            if ((b((11.0) <= (f.fVar72))) != 0) 2749 else 2753
        }
        2755 -> {
            f.dVar30 = f.param_6
            2754
        }
        2756 -> {
            if ((b((f.fVar42) < (7.0))) != 0) 2755 else 2746
        }
        2757 -> {
            f.fVar66 = f32(0.0)
            2756
        }
        2758 -> {
            f.fVar66 = f32(((((5.0) - (f.fVar42))) * (0.5)))
            2746
        }
        2759 -> {
            f.fVar66 = f32(((((5.0) - (f.param_6))) * (0.5)))
            2746
        }
        2760 -> {
            if ((b((0.6) <= (((f.param_6) + (-(5.0)))))) != 0) 2758 else 2759
        }
        2761 -> {
            230
        }
        2762 -> {
            f.dVar30 = ((((f.dVar28) - (f.dVar30))) * (0.5))
            2761
        }
        2763 -> {
            352
        }
        2764 -> {
            286
        }
        2765 -> {
            f.dVar30 = ((5.5) - (f.dVar30))
            2764
        }
        2766 -> {
            if ((b((((f.dVar30) + (-(5.5)))) < (0.5))) != 0) 2765 else 2763
        }
        2767 -> {
            f.fVar66 = f32(0.0)
            2766
        }
        2768 -> {
            if ((b((0.6) <= (((f.dVar30) + (DAT_0012f158))))) != 0) 2767 else 2762
        }
        2769 -> {
            f.dVar28 = DAT_0012f150
            2768
        }
        2770 -> {
            f.dVar28 = 5.1
            2762
        }
        2771 -> {
            if ((b((0.6) <= (((f.dVar30) + (-(5.1)))))) != 0) 2769 else 2770
        }
        2772 -> {
            if ((b((11.0) <= (f.fVar72))) != 0) 2771 else 2760
        }
        2773 -> {
            if ((b(((b((1.5) <= (f.fVar62))) != 0) || ((b((DAT_0012ee80) <= (f.fVar67))) != 0))) != 0) 2757 else 2772
        }
        2774 -> {
            if ((b((6.0) < (f.fVar42))) != 0) 2773 else 2745
        }
        2775 -> {
            if ((b((10.0) <= (f.fVar72))) != 0) 2774 else 2432
        }
        2776 -> {
            if ((b(((b((0x360) < (f.param_14))) != 0) || ((b((DAT_0012ee90) <= (f.dVar30))) != 0))) != 0) 2775 else 2072
        }
        2777 -> {
            352
        }
        2778 -> {
            f.fVar66 = f32(((4.5) - (f.param_6)))
            2777
        }
        2779 -> {
            if ((b(((b((((f.param_6) + (-(4.5)))) < (0.5))) != 0) && ((b((((f.dVar89) + (-(4.5)))) < (0.0))) != 0))) != 0) 2778 else 2777
        }
        2780 -> {
            286
        }
        2781 -> {
            f.dVar30 = ((DAT_0012f030) - (f.dVar30))
            2780
        }
        2782 -> {
            if ((b((((f.param_6) + (DAT_0012f0a0))) < (0.6))) != 0) 2781 else 2777
        }
        2783 -> {
            if ((b((f.fVar84) <= (1.0))) != 0) 2779 else 2782
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep87(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2784 -> {
            f.fVar66 = f32(f32(((((((6.6) - (f.dVar28))) - (f.dVar52))) / (3.0))))
            2777
        }
        2785 -> {
            if ((b((((f.dVar28) + (-(3.3)))) < (0.5))) != 0) 2784 else 2777
        }
        2786 -> {
            f.fVar66 = f32(f32(((f.dVar28) - (f.dVar30))))
            2777
        }
        2787 -> {
            f.dVar28 = 3.3
            270
        }
        2788 -> {
            f.fVar66 = f32(f32(((((((6.6) - (f.dVar30))) - (f.dVar28))) * (0.5))))
            2777
        }
        2789 -> {
            if ((b((0.6) <= (((f.dVar28) + (-(3.3)))))) != 0) 2787 else 2788
        }
        2790 -> {
            if ((b((0.0) <= (((((6.6) - (f.dVar30))) - (f.dVar52))))) != 0) 2785 else 2789
        }
        2791 -> {
            f.dVar28 = f.param_6
            2790
        }
        2792 -> {
            if ((b((kotlin.math.abs(f32((f.fVar42) - (f.fVar68)))) < (0.5))) != 0) 2783 else 2791
        }
        2793 -> {
            if ((b((DAT_0012f070) < (f.dVar30))) != 0) 2792 else 2777
        }
        2794 -> {
            f.fVar66 = f32(0.0)
            2793
        }
        2795 -> {
            writeF32(f.param_1.plus(400), f32(f.fVar66))
            2777
        }
        2796 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2795
        }
        2797 -> {
            f.fVar66 = f32(f32(((((DAT_0012f030) - (f.dVar75))) * (ARR_0012f2d8[b((DAT_0012f050) < (f.dVar75))]))))
            2796
        }
        2798 -> {
            277
        }
        2799 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            2798
        }
        2800 -> {
            if ((b(((b(((b(((b((f.fVar61) != (0.0))) != 0) || ((b((f.dVar75) <= (DAT_0012f030))) != 0))) != 0) || ((b((DAT_0012f048) <= (f.dVar75))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (DAT_0012f030))) != 0))) != 0) 2799 else 2797
        }
        2801 -> {
            f.param_5 = f32(f.auVar59)
            2800
        }
        2802 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2801
        }
        2803 -> {
            f.auVar59 = f32(f.param_5)
            2802
        }
        2804 -> {
            f.fVar67 = f32(3.2)
            2803
        }
        2805 -> {
            f.fVar67 = f32(2.8)
            2803
        }
        2806 -> {
            if ((b(((b(((b((f.dVar38) <= (DAT_0012ee90))) != 0) || ((b((f.dVar36) <= (8.2))) != 0))) != 0) || ((b(((b((f.dVar75) <= (DAT_0012f038))) != 0) || ((b((f.dVar39) <= (8.2))) != 0))) != 0))) != 0) 2804 else 2805
        }
        2807 -> {
            271
        }
        2808 -> {
            if ((b(((b((f.fVar31) < (60.0))) != 0) && ((b((f32((f.fVar80) + (f32((f32((f.fVar91) - (f.fVar79))) - (f.fVar79))))) < (0.3))) != 0))) != 0) 2807 else 2806
        }
        2809 -> {
            352
        }
        2810 -> {
            289
        }
        2811 -> {
            f.fVar42 = f32(2.5)
            2810
        }
        2812 -> {
            f.fVar66 = f32(readF32(f.pjVar4))
            2811
        }
        2813 -> {
            if ((b((readI32(f.param_1.plus(0x18c))) == (1))) != 0) 2812 else 2809
        }
        2814 -> {
            f.fVar66 = f32(f.fVar61)
            2813
        }
        2815 -> {
            267
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep88(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2816 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2815
        }
        2817 -> {
            f.dVar29 = ((2.5) - (f.dVar75))
            2816
        }
        2818 -> {
            f.dVar28 = ARR_0012f2d8[b((2.8) < (f.dVar75))]
            2817
        }
        2819 -> {
            if ((b(((b(((b(((b((f.fVar32) < (f.fVar76))) != 0) && ((b((f.fVar67) < (3.5))) != 0))) != 0) && ((b((2.5) < (f.fVar67))) != 0))) != 0) && ((b(((b((f.fVar61) == (0.0))) != 0) && ((b((2.5) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0))) != 0) 2818 else 2814
        }
        2820 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 2.5, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2819
        }
        2821 -> {
            f.fVar67 = f32(f.fVar71)
            2820
        }
        2822 -> {
            f.fVar32 = f32(1.0)
            2821
        }
        2823 -> {
            if ((b((2.4) < (readF32(f.param_1.plus(0x298))))) != 0) 2822 else 2806
        }
        2824 -> {
            if ((b((f.fVar31) < (60.0))) != 0) 271 else 2806
        }
        2825 -> {
            if ((b((f.dVar39) <= (DAT_0012f2a0))) != 0) 2808 else 2824
        }
        2826 -> {
            if ((b(((b((DAT_0012ef38) < (readF32(f.param_1.plus(0x1c4))))) != 0) && ((b((f.dVar75) < (3.3))) != 0))) != 0) 2825 else 2806
        }
        2827 -> {
            writeF32(f.param_1.plus(400), f32(f.fVar66))
            2777
        }
        2828 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2827
        }
        2829 -> {
            f.fVar66 = f32(f32(f.dVar28))
            2828
        }
        2830 -> {
            f.dVar28 = ((((3.3) - (f.dVar75))) * (DAT_0012ee70))
            272
        }
        2831 -> {
            if ((b((f.dVar75) <= (DAT_0012f050))) != 0) 2830 else 272
        }
        2832 -> {
            f.dVar28 = ((((3.5) - (f.dVar75))) * (0.5))
            2831
        }
        2833 -> {
            276
        }
        2834 -> {
            if ((b(((b(((b((f.fVar61) != (0.0))) != 0) || ((b((f.fVar32) <= (3.5))) != 0))) != 0) || ((b(((b((4.5) <= (f.fVar32))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.3))) != 0))) != 0))) != 0) 2833 else 2832
        }
        2835 -> {
            f.param_5 = f32(f.auVar56)
            2834
        }
        2836 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, 0.55, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2835
        }
        2837 -> {
            f.fVar32 = f32(f.fVar71)
            2836
        }
        2838 -> {
            f.auVar56 = f32(f.param_5)
            2837
        }
        2839 -> {
            f.fVar67 = f32(3.6)
            2838
        }
        2840 -> {
            if ((b(((f.bVar16) != 0) || ((b((f.bVar12) != (f.bVar13))) != 0))) != 0) 2839 else 2838
        }
        2841 -> {
            f.fVar67 = f32(3.0)
            2840
        }
        2842 -> {
            f.bVar13 = b((0) != 0)
            2841
        }
        2843 -> {
            f.bVar16 = b((b((f.dVar45) == (DAT_0012f218))) != 0)
            2842
        }
        2844 -> {
            f.bVar12 = b((b((f.dVar45) < (DAT_0012f218))) != 0)
            2843
        }
        2845 -> {
            if ((b(((b(!((b((f.dVar45).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012f218).isNaN())) != 0))) != 0))) != 0) 2844 else 2841
        }
        2846 -> {
            f.bVar13 = b((1) != 0)
            2845
        }
        2847 -> {
            f.bVar16 = b((0) != 0)
            2846
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep89(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2848 -> {
            f.bVar12 = b((0) != 0)
            2847
        }
        2849 -> {
            if ((b((f.dVar49) < (DAT_0012f1f8))) != 0) 2848 else 2841
        }
        2850 -> {
            f.bVar13 = b((0) != 0)
            2849
        }
        2851 -> {
            f.bVar16 = b((1) != 0)
            2850
        }
        2852 -> {
            f.bVar12 = b((0) != 0)
            2851
        }
        2853 -> {
            if ((b(((b(((b((f.fVar48) <= (54.0))) != 0) || ((b((1.2) <= (f.dVar28))) != 0))) != 0) || ((b(((b((0.85) <= (f.fVar32))) != 0) && ((b((((((f.dVar30) + (DAT_0012f018))) - (f.dVar75))) <= (f.dVar28))) != 0))) != 0))) != 0) 2826 else 2852
        }
        2854 -> {
            281
        }
        2855 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            2854
        }
        2856 -> {
            if ((b((f.fVar66) == (0.0))) != 0) 2855 else 2777
        }
        2857 -> {
            f.fVar66 = f32(f32(f.dVar28))
            2777
        }
        2858 -> {
            writeF32(f.param_1.plus(400), f32(f32(f.dVar28)))
            2857
        }
        2859 -> {
            f.dVar28 = ((((3.3) - (f.dVar75))) * (f.dVar30))
            274
        }
        2860 -> {
            f.dVar30 = f.dVar28
            2859
        }
        2861 -> {
            if ((b((f.dVar75) <= (f.dVar29))) != 0) 2860 else 2859
        }
        2862 -> {
            f.dVar30 = 0.5
            2861
        }
        2863 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            273
        }
        2864 -> {
            if ((b(((b(((b((4.5) <= (f.fVar32))) != 0) || ((b((f.dVar75) <= (3.3))) != 0))) != 0) || ((b(((b((f.fVar66) != (0.0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.3))) != 0))) != 0))) != 0) 2856 else 2863
        }
        2865 -> {
            f.dVar28 = DAT_0012ee70
            2864
        }
        2866 -> {
            f.dVar29 = DAT_0012f050
            2865
        }
        2867 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, 1.0, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2866
        }
        2868 -> {
            f.fVar32 = f32(f.fVar71)
            2867
        }
        2869 -> {
            f.fVar67 = f32(3.2)
            2868
        }
        2870 -> {
            f.fVar67 = f32(2.7)
            2868
        }
        2871 -> {
            if ((b(((b(((b(((b((f.fVar47) <= (2.0))) != 0) || ((b((f.fVar71) <= (3.0))) != 0))) != 0) || ((b((3.9) <= (f.dVar75))) != 0))) != 0) || ((b((39.0) <= (f.fVar48))) != 0))) != 0) 2869 else 2870
        }
        2872 -> {
            263
        }
        2873 -> {
            f.fVar66 = f32(readF32(f.pjVar4))
            2872
        }
        2874 -> {
            264
        }
        2875 -> {
            if ((b(((b((readI32(f.param_1.plus(0x18c))) != (1))) != 0) || ((b((f.fVar61) != (0.0))) != 0))) != 0) 2874 else 2873
        }
        2876 -> {
            293
        }
        2877 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2876
        }
        2878 -> {
            f.dVar28 = ((DAT_0012f068) - (f.dVar75))
            2877
        }
        2879 -> {
            if ((b((f.dVar75) <= (2.8))) != 0) 2878 else 2877
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep90(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2880 -> {
            f.dVar28 = ((((DAT_0012f068) - (f.dVar75))) * (DAT_0012ef38))
            2879
        }
        2881 -> {
            if ((b(((b(((b((f.fVar62) < (3.5))) != 0) && ((b((2.5) < (f.fVar71))) != 0))) != 0) && ((b(((b(((b((f.fVar61) == (0.0))) != 0) && ((b(((b((DAT_0012ef70) < (f.fVar76))) != 0) && ((b((0.5) < (f.fVar32))) != 0))) != 0))) != 0) && ((b((DAT_0012f068) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0))) != 0) 2880 else 2875
        }
        2882 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2881
        }
        2883 -> {
            f.fVar62 = f32(f.fVar71)
            2882
        }
        2884 -> {
            f.fVar67 = f32(2.5)
            2883
        }
        2885 -> {
            f.fVar67 = f32(3.2)
            2883
        }
        2886 -> {
            if ((b(((b(((b((f.fVar93) <= (f.fVar63))) != 0) || ((b((9.0) <= (f.fVar93))) != 0))) != 0) || ((b((f.fVar66) <= (DAT_0012ef70))) != 0))) != 0) 2884 else 2885
        }
        2887 -> {
            if ((b(((b(((b((f.dVar75) < (DAT_0012f030))) != 0) && ((b((0.35) < (readF32(f.param_1.plus(0x1c4))))) != 0))) != 0) && ((b(((b((0.5) < (f.fVar32))) != 0) || ((b((8.0) < (f32((f.fVar72) - (f.fVar42))))) != 0))) != 0))) != 0) 2886 else 2871
        }
        2888 -> {
            260
        }
        2889 -> {
            f.fVar81 = f32(3.5)
            2888
        }
        2890 -> {
            f.fVar67 = f32(1.0)
            2889
        }
        2891 -> {
            if ((b(((b((f.fVar47) <= (2.0))) != 0) && ((b(((b((f.fVar63) <= (8.5))) != 0) || ((b((f.fVar93) <= (9.0))) != 0))) != 0))) != 0) 2890 else 2887
        }
        2892 -> {
            if ((b((f.fVar72) <= (12.0))) != 0) 2891 else 2887
        }
        2893 -> {
            260
        }
        2894 -> {
            f.fVar81 = f32(3.5)
            2893
        }
        2895 -> {
            f.fVar67 = f32(0.6)
            2894
        }
        2896 -> {
            352
        }
        2897 -> {
            f.fVar66 = f32(readF32(f.pjVar4))
            2896
        }
        2898 -> {
            if ((b((readI32(f.param_1.plus(0x18c))) == (1))) != 0) 2897 else 2896
        }
        2899 -> {
            274
        }
        2900 -> {
            f.dVar28 = ((2.5) - (f.dVar75))
            2899
        }
        2901 -> {
            if ((b((f.dVar75) <= (2.8))) != 0) 2900 else 2899
        }
        2902 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2901
        }
        2903 -> {
            f.dVar28 = ((((2.5) - (f.dVar75))) * (DAT_0012ef38))
            2902
        }
        2904 -> {
            if ((b(((b(((b(((b((f.fVar67) < (3.5))) != 0) && ((b((2.3) < (f.dVar75))) != 0))) != 0) && ((b((DAT_0012ef70) < (f.fVar76))) != 0))) != 0) && ((b((2.5) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0) 2903 else 2898
        }
        2905 -> {
            if ((b((f.fVar66) == (0.0))) != 0) 2904 else 2896
        }
        2906 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 2.3, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2905
        }
        2907 -> {
            f.fVar67 = f32(f.fVar71)
            2906
        }
        2908 -> {
            273
        }
        2909 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2908
        }
        2910 -> {
            352
        }
        2911 -> {
            264
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep91(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2912 -> {
            if ((b(((b((readI32(f.param_1.plus(0x18c))) != (1))) != 0) || ((b(((b((f.fVar61) != (0.0))) != 0) || ((run { run { f.fVar66 = f32(readF32(f.pjVar4)); f32(readF32(f.pjVar4)) }; b((f32((readF32(f.pjVar4)) + (f.param_4))) < (f.fVar62)) }) != 0))) != 0))) != 0) 2911 else 2910
        }
        2913 -> {
            if ((b(((b(((b(((b((f.fVar61) != (0.0))) != 0) || ((b((4.5) <= (f.fVar67))) != 0))) != 0) || ((b((f.dVar75) <= (3.3))) != 0))) != 0) || ((b(((b((f32((readF32(f.param_1.plus(0x26c))) + (readF32(f.param_1.plus(0x270))))) <= (DAT_0012f1e0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.3))) != 0))) != 0))) != 0) 2912 else 2909
        }
        2914 -> {
            f.dVar28 = DAT_0012ee70
            2913
        }
        2915 -> {
            f.dVar29 = DAT_0012f050
            2914
        }
        2916 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.0, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2915
        }
        2917 -> {
            f.fVar67 = f32(f.fVar71)
            2916
        }
        2918 -> {
            259
        }
        2919 -> {
            f.fVar81 = f32(3.5)
            2918
        }
        2920 -> {
            f.fVar67 = f32(1.0)
            2919
        }
        2921 -> {
            if ((b(((b((78.0) < (f.fVar31))) != 0) && ((b(((b((f.fVar63) < (8.0))) != 0) || ((b((f.fVar93) < (8.0))) != 0))) != 0))) != 0) 2920 else 2917
        }
        2922 -> {
            if ((b((readF32(f.param_1.plus(0x1c4))) <= (0.5))) != 0) 2921 else 2907
        }
        2923 -> {
            281
        }
        2924 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            2923
        }
        2925 -> {
            if ((b((f.fVar66) == (0.0))) != 0) 2924 else 2896
        }
        2926 -> {
            293
        }
        2927 -> {
            f.dVar28 = ((2.5) - (f.dVar75))
            2926
        }
        2928 -> {
            if ((b((f.dVar75) <= (2.8))) != 0) 2927 else 2926
        }
        2929 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2928
        }
        2930 -> {
            f.dVar28 = ((((2.5) - (f.dVar75))) * (DAT_0012ef38))
            2929
        }
        2931 -> {
            if ((b(((b(((b((f.fVar67) < (3.5))) != 0) && ((b((2.3) < (f.dVar75))) != 0))) != 0) && ((b(((b((DAT_0012ef70) < (f.fVar32))) != 0) && ((b((2.5) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0))) != 0) 2930 else 2925
        }
        2932 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.0, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2931
        }
        2933 -> {
            f.fVar67 = f32(f.fVar71)
            2932
        }
        2934 -> {
            if ((b(((b(((b((f.fVar35) <= (2.0))) != 0) || ((b(((b((f.fVar72) <= (12.0))) != 0) || ((b((f.dVar39) <= (DAT_0012f0b0))) != 0))) != 0))) != 0) || ((b((DAT_0012f068) <= (f.dVar75))) != 0))) != 0) 2922 else 2933
        }
        2935 -> {
            if ((b(((b((6.0) <= (f32((f.fVar72) - (f.fVar42))))) != 0) || ((b((0.6) <= (f.dVar28))) != 0))) != 0) 2934 else 2895
        }
        2936 -> {
            f.fVar81 = f32(4.7)
            2893
        }
        2937 -> {
            f.fVar67 = f32(0.5)
            2936
        }
        2938 -> {
            if ((b(((b(((b(((b((1.0) <= (f.fVar86))) != 0) || ((b((6.0) <= (f32((f.fVar72) - (f.fVar42))))) != 0))) != 0) || ((b((1.0) <= (f.fVar67))) != 0))) != 0) || ((b((f.fVar48) <= (64.0))) != 0))) != 0) 2935 else 2937
        }
        2939 -> {
            if ((b(((b(((b((f.fVar86) <= (1.0))) != 0) || ((b((f.fVar67) <= (1.0))) != 0))) != 0) || ((b((48.0) <= (f.fVar48))) != 0))) != 0) 2938 else 2892
        }
        2940 -> {
            if ((b(((b((60.0) < (f.fVar48))) != 0) || ((b((f.fVar31) < (66.0))) != 0))) != 0) 2853 else 2939
        }
        2941 -> {
            f.dVar28 = f.fVar67
            2940
        }
        2942 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar62, f.fVar67, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2777
        }
        2943 -> {
            f.fVar62 = f32(4.7)
            275
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep92(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2944 -> {
            f.fVar67 = f32(0.5)
            2943
        }
        2945 -> {
            if ((b(((b(((b((1.0) <= (f.fVar86))) != 0) || ((b((1.0) <= (f.fVar67))) != 0))) != 0) || ((b(((b(uLt(0x2a, ((readI32(f.param_1.plus(0x21c))) - (0x41))))) != 0) || ((b(((b((7.0) <= (f32((f.fVar72) - (f.fVar42))))) != 0) || ((b((60.0) <= (f.fVar31))) != 0))) != 0))) != 0))) != 0) 2941 else 2944
        }
        2946 -> {
            if ((b((f.fVar72) < (12.0))) != 0) 2794 else 2945
        }
        2947 -> {
            260
        }
        2948 -> {
            f.fVar81 = f32(4.7)
            2947
        }
        2949 -> {
            f.fVar67 = f32(0.55)
            2948
        }
        2950 -> {
            352
        }
        2951 -> {
            f.fVar66 = f32(f32(f.dVar29))
            2950
        }
        2952 -> {
            writeF32(f.param_1.plus(400), f32(f32(f.dVar29)))
            2951
        }
        2953 -> {
            f.dVar29 = ((f.dVar29) * (f.dVar28))
            268
        }
        2954 -> {
            f.dVar29 = ((3.3) - (f.dVar75))
            267
        }
        2955 -> {
            f.dVar28 = ARR_0012f2d8[b((f.dVar28) < (f.dVar75))]
            2954
        }
        2956 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2955
        }
        2957 -> {
            269
        }
        2958 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            2957
        }
        2959 -> {
            if ((b(((b(((b((f.dVar75) <= (3.3))) != 0) || ((b((4.3) <= (f.dVar75))) != 0))) != 0) || ((b(((b((f.fVar61) != (0.0))) != 0) || ((b(((b((f.fVar76) <= (f.dVar29))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.3))) != 0))) != 0))) != 0))) != 0) 2958 else 2956
        }
        2960 -> {
            f.dVar28 = DAT_0012f050
            2959
        }
        2961 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2960
        }
        2962 -> {
            f.dVar29 = DAT_0012ef70
            2961
        }
        2963 -> {
            f.fVar67 = f32(3.2)
            2962
        }
        2964 -> {
            if ((b((f.fVar71) <= (5.0))) != 0) 2963 else 2962
        }
        2965 -> {
            f.fVar67 = f32(3.5)
            2964
        }
        2966 -> {
            352
        }
        2967 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 2.5, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2966
        }
        2968 -> {
            if ((b(((b(((b(((b((DAT_0012f0b0) < (f.dVar36))) != 0) && ((b((0.5) < (f.fVar32))) != 0))) != 0) && ((b((15.0) < (f.fVar72))) != 0))) != 0) && ((b((9.0) < (f.fVar63))) != 0))) != 0) 2967 else 2965
        }
        2969 -> {
            275
        }
        2970 -> {
            f.fVar67 = f32(0.8)
            2969
        }
        2971 -> {
            if ((b(((b(((b(((b((4.5) < (f.fVar71))) != 0) && ((b(((b((f.fVar37) < (f.fVar71))) != 0) || ((b((f.fVar40) < (f.fVar71))) != 0))) != 0))) != 0) && ((b((0x6c0) < (f.param_14))) != 0))) != 0) && ((b(((b(((b((60.0) < (f.fVar48))) != 0) && ((b((f.fVar63) < (7.5))) != 0))) != 0) && ((b((f.fVar93) < (8.0))) != 0))) != 0))) != 0) 2970 else 2968
        }
        2972 -> {
            if ((b(((b(((b(((b((DAT_0012ef70) <= (f.fVar84))) != 0) || ((b((9.0) <= (f32((f.fVar72) - (f.param_6))))) != 0))) != 0) || ((b((1.0) <= (f.fVar67))) != 0))) != 0) || ((b((f.fVar48) <= (72.0))) != 0))) != 0) 2971 else 2949
        }
        2973 -> {
            352
        }
        2974 -> {
            260
        }
        2975 -> {
            f.fVar67 = f32(0.45)
            2974
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep93(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        2976 -> {
            if ((b(((b(((b(((b((f.fVar73) < (2.0))) != 0) && ((b((f.fVar90) < (2.0))) != 0))) != 0) && ((b((f.fVar43) < (2.0))) != 0))) != 0) && ((b((54.0) < (f.fVar48))) != 0))) != 0) 2975 else 2973
        }
        2977 -> {
            f.fVar66 = f32(0.0)
            2976
        }
        2978 -> {
            260
        }
        2979 -> {
            f.fVar81 = f32(3.0)
            2978
        }
        2980 -> {
            f.fVar67 = f32(1.0)
            2979
        }
        2981 -> {
            if ((b(((b((((f.fVar37) + (-(3.0)))) < (0.5))) != 0) && ((b((((f.param_6) + (-(3.0)))) < (0.5))) != 0))) != 0) 2980 else 2973
        }
        2982 -> {
            265
        }
        2983 -> {
            f.fVar77 = f32(3.6)
            2982
        }
        2984 -> {
            f.fVar67 = f32(1.0)
            2983
        }
        2985 -> {
            if ((b(((b((f.fVar37) < (4.5))) != 0) && ((b((3.8) < (f.dVar89))) != 0))) != 0) 2984 else 2981
        }
        2986 -> {
            if ((b((1.0) < (f.fVar84))) != 0) 2985 else 2973
        }
        2987 -> {
            f.fVar66 = f32(0.0)
            2986
        }
        2988 -> {
            if ((b((3.9) < (f.dVar52))) != 0) 2977 else 2987
        }
        2989 -> {
            266
        }
        2990 -> {
            f.fVar42 = f32(((((12.0) - (f.fVar42))) - (f.fVar68)))
            2989
        }
        2991 -> {
            286
        }
        2992 -> {
            f.dVar30 = ((6.5) - (f.dVar30))
            2991
        }
        2993 -> {
            if ((b((13.5) <= (f.fVar72))) != 0) 2992 else 2990
        }
        2994 -> {
            if ((b(((b(((b(((b((f.fVar84) < (1.0))) != 0) && ((b((f.fVar67) < (1.0))) != 0))) != 0) && ((b((12.0) < (f.fVar72))) != 0))) != 0) && ((b((f.fVar31) < (96.0))) != 0))) != 0) 2993 else 2973
        }
        2995 -> {
            f.fVar66 = f32(0.0)
            2994
        }
        2996 -> {
            if ((b(((b((f.fVar42) < (6.5))) != 0) || ((b((7.0) <= (f.fVar42))) != 0))) != 0) 2988 else 2995
        }
        2997 -> {
            writeF32(f.param_1.plus(400), f32(f.fVar66))
            2973
        }
        2998 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2997
        }
        2999 -> {
            f.fVar66 = f32(f32(((((3.3) - (f.dVar75))) * (0.6))))
            2998
        }
        3000 -> {
            281
        }
        3001 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            3000
        }
        3002 -> {
            if ((b(((b(((b((4.5) <= (f.fVar67))) != 0) || ((b((f.dVar75) <= (3.3))) != 0))) != 0) || ((b((f.fVar76) <= (DAT_0012ef70))) != 0))) != 0) 3001 else 2999
        }
        3003 -> {
            if ((b((f.fVar66) == (0.0))) != 0) 3002 else 2973
        }
        3004 -> {
            f.param_5 = f32(f.auVar58)
            3003
        }
        3005 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.2, 1.35, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3004
        }
        3006 -> {
            f.fVar67 = f32(f.fVar71)
            3005
        }
        3007 -> {
            f.auVar58 = f32(f.param_5)
            3006
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep94(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3008 -> {
            f.fVar66 = f32(((f.fVar42) * (0.5)))
            2973
        }
        3009 -> {
            f.fVar42 = f32(((6.0) - (f.fVar42)))
            266
        }
        3010 -> {
            if ((b(((b((12.0) < (f.fVar72))) != 0) && ((b((f.fVar31) < (96.0))) != 0))) != 0) 3009 else 2973
        }
        3011 -> {
            f.fVar66 = f32(0.0)
            3010
        }
        3012 -> {
            if ((b(((b(((b((1.0) <= (f.fVar84))) != 0) || ((b((1.0) <= (f.fVar67))) != 0))) != 0) || ((b((6.0) <= (f32((f.fVar72) - (f.fVar42))))) != 0))) != 0) 3007 else 3011
        }
        3013 -> {
            if ((b(((b((f.fVar42) < (6.0))) != 0) || ((b((6.5) <= (f.fVar42))) != 0))) != 0) 2996 else 3012
        }
        3014 -> {
            if ((b(((b((6.0) <= (f.fVar42))) != 0) || ((b((f.dVar30) < (DAT_0012f150))) != 0))) != 0) 3013 else 2972
        }
        3015 -> {
            f.fVar67 = f32(0.5)
            2948
        }
        3016 -> {
            259
        }
        3017 -> {
            f.fVar67 = f32(1.2)
            3016
        }
        3018 -> {
            f.fVar81 = f32(2.8)
            3017
        }
        3019 -> {
            352
        }
        3020 -> {
            264
        }
        3021 -> {
            if ((b(((b(((b((f.iVar24) != (1))) != 0) || ((b((f.fVar61) != (0.0))) != 0))) != 0) || ((run { run { f.fVar66 = f32(readF32(f.pjVar4)); f32(readF32(f.pjVar4)) }; b((f32((readF32(f.pjVar4)) + (f.param_4))) <= (DAT_0012f030)) }) != 0))) != 0) 3020 else 3019
        }
        3022 -> {
            f.fVar26 = f32(f.fVar32)
            269
        }
        3023 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            3022
        }
        3024 -> {
            f.fVar66 = f32(f32(((f.dVar28) * (f.dVar30))))
            3019
        }
        3025 -> {
            writeF32(f.pjVar4, f32(f32(((f.dVar28) * (f.dVar30)))))
            3024
        }
        3026 -> {
            f.dVar30 = DAT_0012ef38
            3025
        }
        3027 -> {
            if ((b((DAT_0012f050) < (f.dVar29))) != 0) 3026 else 3025
        }
        3028 -> {
            f.dVar30 = DAT_0012ee70
            3027
        }
        3029 -> {
            f.dVar29 = f.dVar89
            3028
        }
        3030 -> {
            f.dVar28 = ((3.5) - (f.dVar89))
            3029
        }
        3031 -> {
            f.dVar29 = f.dVar75
            3028
        }
        3032 -> {
            f.dVar28 = ((DAT_0012f030) - (f.dVar75))
            3031
        }
        3033 -> {
            if ((b(((b((4.5) <= (f.fVar67))) != 0) || ((b((f.dVar75) <= (DAT_0012f030))) != 0))) != 0) 3030 else 3032
        }
        3034 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            3033
        }
        3035 -> {
            if ((b(((b((f.fVar61) != (0.0))) != 0) || ((b(((b(((b(((b((DAT_0012f048) <= (f.dVar75))) != 0) || ((b((f.dVar75) <= (DAT_0012f030))) != 0))) != 0) && ((b(((b((4.3) <= (f.dVar89))) != 0) || ((b((f.dVar89) <= (DAT_0012f030))) != 0))) != 0))) != 0) || ((b(((b(((b((66.0) <= (f.fVar48))) != 0) || ((b((-(0.35)) <= (readF32(f.param_1.plus(0x270))))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.3))) != 0))) != 0))) != 0))) != 0) 3023 else 3034
        }
        3036 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.2, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3035
        }
        3037 -> {
            f.fVar32 = f32(f.fVar26)
            3036
        }
        3038 -> {
            f.fVar67 = f32(f.fVar71)
            3037
        }
        3039 -> {
            if ((b(((b((f.fVar47) <= (2.0))) != 0) || ((b((f.fVar93) <= (8.5))) != 0))) != 0) 3038 else 3018
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep95(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3040 -> {
            275
        }
        3041 -> {
            f.fVar67 = f32(1.2)
            3040
        }
        3042 -> {
            if ((b(((b(((b(((b((f.fVar71) < (5.0))) != 0) && ((b((f.fVar43) < (1.5))) != 0))) != 0) && ((b((f.fVar90) < (1.5))) != 0))) != 0) && ((b(((b((f.fVar73) < (1.5))) != 0) && ((b((f.fVar32) < (DAT_0012f200))) != 0))) != 0))) != 0) 3041 else 3039
        }
        3043 -> {
            f.fVar81 = f32(3.5)
            3017
        }
        3044 -> {
            if ((b(((b(((b(((b((DAT_0012f060) < (f.dVar75))) != 0) && ((b((DAT_0012ee90) < (f.dVar38))) != 0))) != 0) && ((b((DAT_0012f040) < (f.fVar32))) != 0))) != 0) && ((b((7.0) < (f.fVar63))) != 0))) != 0) 3043 else 3017
        }
        3045 -> {
            if ((b(((b(((b(((b((1.0) <= (f.fVar43))) != 0) || ((b((1.0) <= (f.fVar90))) != 0))) != 0) || ((b(((b((f.fVar61) <= (3.0))) != 0) || ((b(((b((f.fVar40) <= (3.0))) != 0) || ((b((f.fVar37) <= (3.0))) != 0))) != 0))) != 0))) != 0) || ((b((1.0) <= (f.fVar73))) != 0))) != 0) 3042 else 3044
        }
        3046 -> {
            if ((b(((b(((b(((b((1.0) <= (f.fVar67))) != 0) || ((b((6.0) <= (f32((f.fVar72) - (f.fVar42))))) != 0))) != 0) || ((b((1.0) <= (f.fVar84))) != 0))) != 0) || ((b((f.fVar48) <= (60.0))) != 0))) != 0) 3045 else 3015
        }
        3047 -> {
            if ((b(((b((f.fVar42) <= (4.5))) != 0) || ((b((DAT_0012f150) <= (f.dVar30))) != 0))) != 0) 3014 else 3046
        }
        3048 -> {
            f.fVar62 = f32(f.fVar71)
            3047
        }
        3049 -> {
            if ((b(((b((f.fVar42) < (3.0))) != 0) || ((b((3.8) < (f.dVar30))) != 0))) != 0) 3048 else 2946
        }
        3050 -> {
            286
        }
        3051 -> {
            f.dVar30 = ((3.8) - (f.dVar30))
            3050
        }
        3052 -> {
            if ((b((((f.dVar30) + (-(3.8)))) < (0.5))) != 0) 3051 else 2777
        }
        3053 -> {
            f.fVar66 = f32(0.0)
            3052
        }
        3054 -> {
            264
        }
        3055 -> {
            if ((b(((b(((b((readI32(f.param_1.plus(0x18c))) != (1))) != 0) || ((b((f.fVar61) != (0.0))) != 0))) != 0) || ((run { run { f.fVar66 = f32(readF32(f.pjVar4)); f32(readF32(f.pjVar4)) }; b((f32((readF32(f.pjVar4)) + (f.param_4))) <= (f.fVar62)) }) != 0))) != 0) 3054 else 2777
        }
        3056 -> {
            268
        }
        3057 -> {
            f.dVar29 = ((f.dVar29) * (f.dVar28))
            3056
        }
        3058 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            3057
        }
        3059 -> {
            f.dVar29 = ((DAT_0012f030) - (f.dVar75))
            3058
        }
        3060 -> {
            f.dVar28 = ARR_0012f2d8[b((DAT_0012f050) < (f.dVar75))]
            3059
        }
        3061 -> {
            if ((b(((b(((b((f.fVar61) == (0.0))) != 0) && ((b((f.fVar32) < (4.5))) != 0))) != 0) && ((b(((b((DAT_0012f030) < (f.dVar75))) != 0) && ((b(((b(((b((11.0) < (f.param_12))) != 0) && ((b((1.0) < (f.fVar47))) != 0))) != 0) && ((b((DAT_0012f030) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0))) != 0))) != 0) 3060 else 3055
        }
        3062 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3061
        }
        3063 -> {
            f.fVar32 = f32(f.fVar71)
            3062
        }
        3064 -> {
            f.fVar67 = f32(3.2)
            3063
        }
        3065 -> {
            if ((b((f.fVar48) <= (48.0))) != 0) 3064 else 3063
        }
        3066 -> {
            f.fVar67 = f32(3.5)
            3065
        }
        3067 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 2.8, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            2777
        }
        3068 -> {
            if ((b(((b(((b(((b((f.fVar63) <= (8.5))) != 0) && ((b((f.fVar93) <= (8.5))) != 0))) != 0) || ((b((f.dVar38) <= (DAT_0012ee90))) != 0))) != 0) || ((b(((b((DAT_0012f048) <= (f.dVar75))) != 0) || ((b((f.dVar75) <= (DAT_0012f068))) != 0))) != 0))) != 0) 3066 else 3067
        }
        3069 -> {
            259
        }
        3070 -> {
            f.fVar67 = f32(1.0)
            3069
        }
        3071 -> {
            f.fVar81 = f32(3.5)
            3070
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep96(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3072 -> {
            f.fVar81 = f32(3.2)
            3070
        }
        3073 -> {
            if ((b(((b(((b((f.dVar38) <= (1.2))) != 0) || ((b(((b((42.0) <= (f.fVar48))) != 0) && ((b((0.3) <= (f.fVar85))) != 0))) != 0))) != 0) || ((b(((b((f.fVar63) <= (7.0))) != 0) && ((b((f.fVar93) <= (7.0))) != 0))) != 0))) != 0) 3071 else 3072
        }
        3074 -> {
            f.fVar81 = f32(3.0)
            3070
        }
        3075 -> {
            259
        }
        3076 -> {
            f.fVar81 = f32(2.8)
            3075
        }
        3077 -> {
            f.fVar67 = f32(1.2)
            3076
        }
        3078 -> {
            if ((b(((b((2.0) < (f.fVar47))) != 0) && ((b(((b((f.dVar75) < (DAT_0012f030))) != 0) || ((b(((b(((b((9.0) < (f.fVar63))) != 0) && ((b((f.fVar71) < (3.5))) != 0))) != 0) && ((b((9.0) < (f.fVar93))) != 0))) != 0))) != 0))) != 0) 3077 else 3074
        }
        3079 -> {
            if ((b(((b((f.dVar39) <= (8.2))) != 0) || ((b(((b((f.dVar36) <= (8.2))) != 0) || ((b((72.0) <= (f.fVar31))) != 0))) != 0))) != 0) 3073 else 3078
        }
        3080 -> {
            if ((b(((b((54.0) < (f.fVar48))) != 0) || ((b(((b((f.fVar63) < (7.5))) != 0) || ((b((f.fVar93) < (7.5))) != 0))) != 0))) != 0) 3079 else 3068
        }
        3081 -> {
            303
        }
        3082 -> {
            f.bVar12 = b((0) != 0)
            3081
        }
        3083 -> {
            f.bVar13 = b((b((f.fVar42) == (f.fVar62))) != 0)
            3082
        }
        3084 -> {
            f.bVar16 = b((b((f.fVar42) < (f.fVar62))) != 0)
            3083
        }
        3085 -> {
            if ((b(((b(!((b((f.fVar42).isNaN())) != 0))) != 0) && ((b(!((b((f.fVar62).isNaN())) != 0))) != 0))) != 0) 3084 else 3081
        }
        3086 -> {
            f.bVar12 = b((1) != 0)
            3085
        }
        3087 -> {
            f.bVar13 = b((0) != 0)
            3086
        }
        3088 -> {
            f.bVar16 = b((0) != 0)
            3087
        }
        3089 -> {
            f.fVar42 = f32(f32((f.fVar66) + (f.param_4)))
            278
        }
        3090 -> {
            f.fVar66 = f32(readF32(f.pjVar4))
            3089
        }
        3091 -> {
            if ((b((f.iVar24) == (1))) != 0) 3090 else 2777
        }
        3092 -> {
            f.fVar66 = f32(f.fVar61)
            3091
        }
        3093 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            277
        }
        3094 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            2777
        }
        3095 -> {
            writeF32(f.param_1.plus(400), f32(f.fVar66))
            3094
        }
        3096 -> {
            f.fVar66 = f32(f32(((f.dVar28) * (f32((f.fVar62) - (f.fVar67))))))
            3095
        }
        3097 -> {
            f.dVar28 = DAT_0012ee70
            3096
        }
        3098 -> {
            if ((b((f.dVar75) <= (3.3))) != 0) 3097 else 3096
        }
        3099 -> {
            f.dVar28 = 0.5
            3098
        }
        3100 -> {
            if ((b(((b(((b((f.fVar67) <= (f.fVar62))) != 0) || ((b((f.fVar61) != (0.0))) != 0))) != 0) || ((b(((b((3.9) <= (f.dVar75))) != 0) || ((b(((b((f.fVar76) <= (DAT_0012ef70))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (f.fVar62))) != 0))) != 0))) != 0))) != 0) 276 else 3099
        }
        3101 -> {
            f.param_5 = f32(f.auVar55)
            3100
        }
        3102 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.0, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3101
        }
        3103 -> {
            f.fVar67 = f32(f.fVar71)
            3102
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep97(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3104 -> {
            f.auVar55 = f32(f.param_5)
            3103
        }
        3105 -> {
            if ((b(((b((f.fVar93) <= (8.5))) != 0) || ((b((readF32(f.param_1.plus(0x1c4))) <= (0.5))) != 0))) != 0) 3080 else 3104
        }
        3106 -> {
            f.fVar66 = f32(f32(f.dVar28))
            2777
        }
        3107 -> {
            writeF32(f.param_1.plus(400), f32(f32(f.dVar28)))
            3106
        }
        3108 -> {
            f.dVar28 = ((((3.3) - (f.dVar75))) * (f.dVar28))
            279
        }
        3109 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            3108
        }
        3110 -> {
            f.dVar28 = DAT_0012ee70
            3109
        }
        3111 -> {
            if ((b((f.dVar75) <= (DAT_0012f050))) != 0) 3110 else 3109
        }
        3112 -> {
            f.dVar28 = 0.5
            3111
        }
        3113 -> {
            281
        }
        3114 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            3113
        }
        3115 -> {
            if ((b(((b(((b(((b((f.dVar75) <= (3.3))) != 0) || ((b((4.3) <= (f.dVar75))) != 0))) != 0) || ((b((DAT_0012f048) <= (f.dVar30))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.3))) != 0))) != 0) 3114 else 3112
        }
        3116 -> {
            if ((b((f.fVar66) == (0.0))) != 0) 3115 else 2777
        }
        3117 -> {
            f.param_5 = f32(f.auVar53)
            3116
        }
        3118 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.5, 1.0, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3117
        }
        3119 -> {
            336
        }
        3120 -> {
            f.fVar77 = f32(4.3)
            3119
        }
        3121 -> {
            f.fVar67 = f32(0.55)
            3120
        }
        3122 -> {
            if ((b(((b(((b((f.fVar72) < (13.0))) != 0) && ((b((f.fVar31) < (54.0))) != 0))) != 0) && ((b(((b((f.fVar72) < (10.0))) != 0) || ((b((f.fVar63) < (7.5))) != 0))) != 0))) != 0) 3121 else 3118
        }
        3123 -> {
            f.auVar53 = f32(f.param_5)
            3122
        }
        3124 -> {
            260
        }
        3125 -> {
            f.fVar81 = f32(4.7)
            3124
        }
        3126 -> {
            f.fVar67 = f32(0.5)
            3125
        }
        3127 -> {
            if ((b(((b((72.0) < (f.fVar48))) != 0) && ((b(((b((f.fVar72) < (10.0))) != 0) || ((b((f.fVar63) < (7.5))) != 0))) != 0))) != 0) 3126 else 3123
        }
        3128 -> {
            if ((b(((b((f32((f.fVar72) - (f.fVar42))) < (8.0))) != 0) && ((b((f.fVar31) < (72.0))) != 0))) != 0) 3127 else 3123
        }
        3129 -> {
            if ((b(((b(((b((1.0) <= (f.fVar86))) != 0) || ((b((1.0) <= (f.fVar67))) != 0))) != 0) || ((b((readI32(f.param_1.plus(0x21c))) < (0x3d))) != 0))) != 0) 3105 else 3128
        }
        3130 -> {
            if ((b((f.fVar72) <= (12.0))) != 0) 3053 else 3129
        }
        3131 -> {
            if ((b(((b((4.5) <= (f.fVar42))) != 0) || ((b((f.dVar30) <= (3.8))) != 0))) != 0) 3049 else 3130
        }
        3132 -> {
            281
        }
        3133 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            3132
        }
        3134 -> {
            280
        }
        3135 -> {
            f.dVar28 = 3.3
            3134
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep98(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3136 -> {
            if ((b(((b(((b((3.3) < (f.dVar75))) != 0) && ((b((f.dVar75) < (4.6))) != 0))) != 0) && ((b((DAT_0012f030) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0) 3135 else 3133
        }
        3137 -> {
            if ((b((f.fVar66) == (0.0))) != 0) 3136 else 2777
        }
        3138 -> {
            f.param_5 = f32(f.auVar54)
            3137
        }
        3139 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.0, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3138
        }
        3140 -> {
            f.fVar66 = f32(readF32(f.pjVar4))
            2777
        }
        3141 -> {
            if ((b((f.iVar24) == (1))) != 0) 3140 else 2777
        }
        3142 -> {
            f.iVar24 = readI32(f.param_1.plus(0x18c))
            281
        }
        3143 -> {
            279
        }
        3144 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            3143
        }
        3145 -> {
            f.dVar28 = ((((f.dVar28) - (f.dVar75))) * (0.6))
            3144
        }
        3146 -> {
            f.dVar28 = 2.3
            280
        }
        3147 -> {
            if ((b(((b(((b((2.3) < (f.dVar75))) != 0) && ((b((f.dVar75) < (DAT_0012f050))) != 0))) != 0) && ((b((2.3) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0) 3146 else 3142
        }
        3148 -> {
            if ((b((f.fVar66) == (0.0))) != 0) 3147 else 2777
        }
        3149 -> {
            f.param_5 = f32(f.auVar54)
            3148
        }
        3150 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 2.5, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3149
        }
        3151 -> {
            if ((b(((b(((b((readF32(f.param_1.plus(0x1c4))) <= (0.5))) != 0) || ((b(((b((f32((f.fVar72) - (f.fVar42))) <= (8.0))) != 0) && ((b((f.fVar32) <= (DAT_0012ef70))) != 0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (2.3))) != 0))) != 0) 3139 else 3150
        }
        3152 -> {
            f.auVar54 = f32(f.param_5)
            3151
        }
        3153 -> {
            if ((b((10.0) < (f.fVar72))) != 0) 3152 else 2777
        }
        3154 -> {
            f.fVar66 = f32(0.0)
            3153
        }
        3155 -> {
            260
        }
        3156 -> {
            f.fVar81 = f32(4.7)
            3155
        }
        3157 -> {
            f.fVar67 = f32(0.5)
            3156
        }
        3158 -> {
            if ((b(((b(((b(((b((f.fVar86) < (1.0))) != 0) && ((b((f.fVar67) < (1.0))) != 0))) != 0) && ((b((f32((f.fVar72) - (f.fVar42))) < (6.0))) != 0))) != 0) && ((b((0x3c) < (readI32(f.param_1.plus(0x21c))))) != 0))) != 0) 3157 else 3154
        }
        3159 -> {
            278
        }
        3160 -> {
            f.fVar42 = f32(f32((f.fVar42) + (f.fVar66)))
            3159
        }
        3161 -> {
            f.fVar66 = f32(readF32(f.pjVar4))
            3160
        }
        3162 -> {
            if ((b((readI32(f.param_1.plus(0x18c))) == (1))) != 0) 3161 else 2777
        }
        3163 -> {
            f.fVar66 = f32(f.fVar61)
            3162
        }
        3164 -> {
            285
        }
        3165 -> {
            f.dVar28 = ((((3.3) - (f.dVar75))) * (f.dVar28))
            3164
        }
        3166 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            3165
        }
        3167 -> {
            f.dVar28 = DAT_0012ee70
            3166
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep99(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3168 -> {
            if ((b((f.dVar75) <= (DAT_0012f050))) != 0) 3167 else 3166
        }
        3169 -> {
            f.dVar28 = 0.5
            3168
        }
        3170 -> {
            if ((b(((b((f.fVar61) == (0.0))) != 0) && ((b(((b(((b((3.5) < (f.fVar71))) != 0) && ((b((f.dVar75) < (4.6))) != 0))) != 0) && ((b((3.3) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0))) != 0) 3169 else 3163
        }
        3171 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.2, 1.1, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3170
        }
        3172 -> {
            284
        }
        3173 -> {
            f.dVar51 = f.dVar29
            3172
        }
        3174 -> {
            if ((b((f.dVar75) <= (f.dVar30))) != 0) 3173 else 3172
        }
        3175 -> {
            f.dVar51 = 0.6
            3174
        }
        3176 -> {
            f.dVar28 = ((2.3) - (f.dVar75))
            3175
        }
        3177 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            3176
        }
        3178 -> {
            if ((b(((b(((b((f.fVar71) < (4.0))) != 0) && ((b((f.fVar61) == (0.0))) != 0))) != 0) && ((b(((b((f.fVar32) < (f.fVar71))) != 0) && ((b((2.3) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0))) != 0) 3177 else 3163
        }
        3179 -> {
            f.dVar29 = DAT_0012ee70
            3178
        }
        3180 -> {
            f.dVar30 = DAT_0012f068
            3179
        }
        3181 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 2.3, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3180
        }
        3182 -> {
            283
        }
        3183 -> {
            if ((b(((b((f.fVar63) <= (8.0))) != 0) || ((b(((b((42.0) <= (f.fVar48))) != 0) && ((b(((b((54.0) <= (f.fVar48))) != 0) || ((b((f.fVar63) <= (9.0))) != 0))) != 0))) != 0))) != 0) 3182 else 3181
        }
        3184 -> {
            if ((b((readF32(f.param_1.plus(0x1c4))) <= (DAT_0012ef38))) != 0) 283 else 3183
        }
        3185 -> {
            282
        }
        3186 -> {
            f.fVar67 = f32(4.2)
            3185
        }
        3187 -> {
            f.fVar32 = f32(0.55)
            3186
        }
        3188 -> {
            if ((b(((b(((b((f.fVar86) < (1.0))) != 0) && ((b((f32((f.fVar72) - (f.fVar42))) < (7.0))) != 0))) != 0) && ((b(((b((f.fVar67) < (1.0))) != 0) && ((b((72.0) < (f.fVar48))) != 0))) != 0))) != 0) 3187 else 3184
        }
        3189 -> {
            352
        }
        3190 -> {
            f.fVar66 = f32(((((((6.0) - (f.fVar42))) - (f.fVar68))) * (0.5)))
            3189
        }
        3191 -> {
            if ((b((f.param_14) < (0x360))) != 0) 3190 else 3188
        }
        3192 -> {
            264
        }
        3193 -> {
            if ((b(((b(((b((readI32(f.param_1.plus(0x18c))) != (1))) != 0) || ((b((f.fVar61) != (0.0))) != 0))) != 0) || ((run { run { f.fVar66 = f32(readF32(f.pjVar4)); f32(readF32(f.pjVar4)) }; b((f32((f.fVar42) + (readF32(f.pjVar4)))) <= (f.fVar32)) }) != 0))) != 0) 3192 else 2777
        }
        3194 -> {
            284
        }
        3195 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            3194
        }
        3196 -> {
            f.dVar28 = ((2.5) - (f.dVar75))
            3195
        }
        3197 -> {
            f.dVar51 = ARR_0012f2d8[b((2.8) < (f.dVar75))]
            3196
        }
        3198 -> {
            if ((b(((b(((b((f.fVar61) == (0.0))) != 0) && ((b((f.fVar32) < (f.fVar71))) != 0))) != 0) && ((b(((b((f.dVar75) < (DAT_0012f050))) != 0) && ((b((f.fVar32) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0))) != 0) 3197 else 3193
        }
        3199 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 2.5, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3198
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep100(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3200 -> {
            264
        }
        3201 -> {
            if ((b(((b((readI32(f.param_1.plus(0x18c))) != (1))) != 0) || ((b(((b((f.fVar61) != (0.0))) != 0) || ((run { run { f.fVar66 = f32(readF32(f.pjVar4)); f32(readF32(f.pjVar4)) }; b((f32((f.fVar42) + (readF32(f.pjVar4)))) <= (f.fVar62)) }) != 0))) != 0))) != 0) 3200 else 2777
        }
        3202 -> {
            f.fVar66 = f32(f32(f.dVar28))
            2777
        }
        3203 -> {
            writeF32(f.param_1.plus(400), f32(f32(f.dVar28)))
            3202
        }
        3204 -> {
            f.dVar28 = ((f.dVar28) * (f.dVar51))
            285
        }
        3205 -> {
            f.dVar51 = ARR_0012f2d8[b((f.dVar29) < (f.dVar75))]
            284
        }
        3206 -> {
            f.dVar28 = ((3.3) - (f.dVar75))
            3205
        }
        3207 -> {
            writeI32(f.param_1.plus(0x18c), 1)
            3206
        }
        3208 -> {
            if ((b(((b(((b((f.fVar61) != (0.0))) != 0) || ((b((4.6) <= (f.dVar75))) != 0))) != 0) || ((b(((b((f.dVar75) <= (DAT_0012f030))) != 0) || ((b(((b((f.fVar76) <= (DAT_0012ef70))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.3))) != 0))) != 0))) != 0))) != 0) 3201 else 3207
        }
        3209 -> {
            f.dVar29 = DAT_0012f050
            3208
        }
        3210 -> {
            f.fVar61 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.0, 1.2, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3209
        }
        3211 -> {
            if ((b((0.5) < (readF32(f.param_1.plus(0x1c4))))) != 0) 3199 else 3210
        }
        3212 -> {
            if ((b(((b(((b(((b((f.fVar93) <= (9.0))) != 0) || ((b((f32((f.fVar72) - (f.fVar42))) <= (6.0))) != 0))) != 0) || ((b((60.0) <= (f.fVar48))) != 0))) != 0) || ((b((f.fVar63) <= (9.0))) != 0))) != 0) 3191 else 3211
        }
        3213 -> {
            352
        }
        3214 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, f.fVar32, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3213
        }
        3215 -> {
            f.fVar67 = f32(2.8)
            282
        }
        3216 -> {
            f.fVar32 = f32(1.3)
            3215
        }
        3217 -> {
            if ((b(((b(((b((2.5) < (f.fVar35))) != 0) && ((b((DAT_0012f0b0) < (f.dVar39))) != 0))) != 0) && ((b((0.6) < (readF32(f.param_1.plus(0x1c4))))) != 0))) != 0) 3216 else 3212
        }
        3218 -> {
            f.fVar32 = f32(2.5)
            3217
        }
        3219 -> {
            336
        }
        3220 -> {
            f.fVar67 = f32(1.3)
            3219
        }
        3221 -> {
            f.fVar77 = f32(3.0)
            3220
        }
        3222 -> {
            f.fVar77 = f32(3.3)
            3220
        }
        3223 -> {
            if ((b(((b((f.fVar48) <= (48.0))) != 0) || ((b((f.fVar66) <= (1.0))) != 0))) != 0) 3221 else 3222
        }
        3224 -> {
            f.auVar53 = f32(f.param_5)
            3223
        }
        3225 -> {
            if ((b(((b((DAT_0012f218) < (f.dVar45))) != 0) && ((b((f.dVar49) < (DAT_0012f2b8))) != 0))) != 0) 3224 else 3218
        }
        3226 -> {
            234
        }
        3227 -> {
            f.dVar30 = ((3.5) - (f.param_6))
            3226
        }
        3228 -> {
            f.dVar28 = 0.6
            3227
        }
        3229 -> {
            if ((b((((f.param_6) + (-(3.5)))) < (0.5))) != 0) 3228 else 2777
        }
        3230 -> {
            f.fVar66 = f32(0.0)
            3229
        }
        3231 -> {
            f.fVar66 = f32(f32(((DAT_0012f060) - (f.param_6))))
            2777
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep101(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3232 -> {
            if ((b((((f.param_6) + (DAT_0012f288))) < (0.5))) != 0) 3231 else 2777
        }
        3233 -> {
            f.fVar66 = f32(0.0)
            3232
        }
        3234 -> {
            f.fVar66 = f32(((f32((f.fVar61) - (f.fVar68))) * (0.5)))
            2777
        }
        3235 -> {
            if ((b((3.0) <= (f.param_6))) != 0) 3234 else 2777
        }
        3236 -> {
            f.fVar66 = f32(0.0)
            3235
        }
        3237 -> {
            266
        }
        3238 -> {
            f.fVar42 = f32(((3.0) - (f.fVar42)))
            3237
        }
        3239 -> {
            if ((b((((f.fVar42) + (-(3.0)))) < (0.5))) != 0) 3238 else 2777
        }
        3240 -> {
            f.fVar66 = f32(0.0)
            3239
        }
        3241 -> {
            222
        }
        3242 -> {
            if ((b((((f.param_6) + (-(3.0)))) < (0.5))) != 0) 3241 else 3240
        }
        3243 -> {
            if ((b((f32((f.fVar61) - (f.fVar68))) <= (0.0))) != 0) 3236 else 3242
        }
        3244 -> {
            f.fVar61 = f32(((6.0) - (f.fVar42)))
            3243
        }
        3245 -> {
            if ((b((f.fVar84) <= (1.0))) != 0) 3233 else 3244
        }
        3246 -> {
            230
        }
        3247 -> {
            f.dVar30 = ((((4.5) - (f.dVar52))) * (0.5))
            3246
        }
        3248 -> {
            f.dVar30 = ((((DAT_0012f030) - (f.dVar30))) * (0.5))
            3246
        }
        3249 -> {
            266
        }
        3250 -> {
            f.fVar42 = f32(((((6.0) - (f.param_6))) - (f.fVar42)))
            3249
        }
        3251 -> {
            if ((b((((f.param_6) + (DAT_0012f0a0))) < (0.5))) != 0) 3250 else 3248
        }
        3252 -> {
            if ((b((f.fVar84) < (1.0))) != 0) 3247 else 3251
        }
        3253 -> {
            if ((b((0.5) <= (kotlin.math.abs(f32((f.fVar68) - (f.fVar42)))))) != 0) 3252 else 3245
        }
        3254 -> {
            if ((b((2.5) <= (f.fVar42))) != 0) 3230 else 3253
        }
        3255 -> {
            if ((b((12.0) < (f.fVar72))) != 0) 3225 else 3254
        }
        3256 -> {
            if ((b(uLt(((f.param_14) - (0x241)), 0x11f))) != 0) 3158 else 3255
        }
        3257 -> {
            if ((b((3.0) <= (f.fVar42))) != 0) 3131 else 3256
        }
        3258 -> {
            f.fVar86 = f32(kotlin.math.abs(f32((f.fVar68) - (f.fVar33))))
            3257
        }
        3259 -> {
            f.fVar62 = f32(3.0)
            3258
        }
        3260 -> {
            if ((b((12.0) <= (f.fVar72))) != 0) 3259 else 2776
        }
        3261 -> {
            if ((b((84.0) <= (f.fVar31))) != 0) 2056 else 3260
        }
        3262 -> {
            f.fVar81 = f32(f.fVar71)
            3261
        }
        3263 -> {
            f.dVar82 = f.fVar61
            3262
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep102(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3264 -> {
            if ((b((f.fVar31) <= (0.0))) != 0) 1787 else 3263
        }
        3265 -> {
            f.dVar78 = f.fVar25
            3264
        }
        3266 -> {
            f.dVar87 = DAT_0012ef70
            3265
        }
        3267 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar77, f.fVar67, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            352
        }
        3268 -> {
            f.fVar77 = f32(3.2)
            351
        }
        3269 -> {
            f.fVar67 = f32(1.2)
            3268
        }
        3270 -> {
            f.fVar67 = f32(1.0)
            351
        }
        3271 -> {
            f.fVar67 = f32(1.2)
            351
        }
        3272 -> {
            336
        }
        3273 -> {
            f.fVar67 = f32(1.0)
            3272
        }
        3274 -> {
            f.fVar77 = f32(f32(((f.dVar75) + (0.3))))
            3273
        }
        3275 -> {
            f.fVar77 = f32(3.5)
            3272
        }
        3276 -> {
            f.fVar67 = f32(1.2)
            3275
        }
        3277 -> {
            if ((b((3.0) <= (f.fVar71))) != 0) 3274 else 3276
        }
        3278 -> {
            f.auVar53 = f32(f.param_5)
            3277
        }
        3279 -> {
            if ((b(((b(((b((f.dVar45) <= (DAT_0012f230))) != 0) || ((b((-(0.3)) <= (f.dVar49))) != 0))) != 0) || ((b((DAT_0012f228) <= (f.fVar69))) != 0))) != 0) 3278 else 3271
        }
        3280 -> {
            if ((b(((b((f.fVar88) < (1.5))) != 0) || ((b(((b((f.dVar45) < (0.3))) != 0) && ((b((f.fVar69) < (DAT_0012f178))) != 0))) != 0))) != 0) 3270 else 3279
        }
        3281 -> {
            if ((b((f.fVar77) < (3.0))) != 0) 3269 else 3280
        }
        3282 -> {
            249
        }
        3283 -> {
            if ((b(((b(((b((0.35) <= (f.dVar45))) != 0) || ((b((f.fVar91) <= (7.5))) != 0))) != 0) || ((b((DAT_0012f2a8) <= (f.fVar91))) != 0))) != 0) 3282 else 3281
        }
        3284 -> {
            336
        }
        3285 -> {
            f.auVar53 = f32(f.param_5)
            3284
        }
        3286 -> {
            f.fVar67 = f32(1.0)
            349
        }
        3287 -> {
            f.fVar77 = f32(3.5)
            3286
        }
        3288 -> {
            if ((b(((b(((b((DAT_0012f030) <= (f.dVar75))) != 0) || ((b((DAT_0012f048) <= (f.dVar29))) != 0))) != 0) || ((b(((b((f.dVar38) <= (0.7))) != 0) || ((b(((b(((b((10.0) <= (f.fVar72))) != 0) || ((b((f.fVar93) <= (7.0))) != 0))) != 0) || ((run { run { f.fVar77 = f32(f.fVar71); f32(f.fVar71) }; b((60.0) <= (f.fVar31)) }) != 0))) != 0))) != 0))) != 0) 3287 else 3286
        }
        3289 -> {
            342
        }
        3290 -> {
            f.fVar32 = f32(0.85)
            3289
        }
        3291 -> {
            if ((b(((b(((b((3.5) < (f.fVar71))) != 0) && ((b((f.fVar43) < (0.5))) != 0))) != 0) && ((b(((b((f.fVar90) < (0.5))) != 0) && ((b((f.fVar73) < (0.5))) != 0))) != 0))) != 0) 3290 else 3288
        }
        3292 -> {
            f.fVar67 = f32(0.85)
            349
        }
        3293 -> {
            347
        }
        3294 -> {
            f.fVar67 = f32(0.85)
            3293
        }
        3295 -> {
            if ((b((4.1) <= (f.dVar87))) != 0) 3294 else 3292
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep103(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3296 -> {
            344
        }
        3297 -> {
            f.fVar67 = f32(0.85)
            3296
        }
        3298 -> {
            if ((b(((b(((b(((b((f.fVar73) < (0.5))) != 0) && ((b((f.fVar90) < (0.5))) != 0))) != 0) && ((b((f.fVar43) < (0.5))) != 0))) != 0) && ((b((f.fVar77) < (f.fVar71))) != 0))) != 0) 3297 else 3295
        }
        3299 -> {
            f.fVar67 = f32(1.0)
            349
        }
        3300 -> {
            348
        }
        3301 -> {
            if ((b(((b(((b((f.fVar73) < (0.5))) != 0) && ((b((f.fVar90) < (0.5))) != 0))) != 0) && ((b(((b((f.fVar43) < (0.5))) != 0) && ((b(((b((1.5) < (f.fVar47))) != 0) || ((b((f.fVar77) < (f.fVar71))) != 0))) != 0))) != 0))) != 0) 3300 else 3299
        }
        3302 -> {
            if ((b(((b(((b((DAT_0012ee78) <= (f.fVar43))) != 0) || ((b((DAT_0012ee78) <= (f.fVar73))) != 0))) != 0) || ((b((DAT_0012ee78) <= (f.fVar90))) != 0))) != 0) 3298 else 3301
        }
        3303 -> {
            f.fVar77 = f32(3.5)
            349
        }
        3304 -> {
            f.fVar67 = f32(1.0)
            347
        }
        3305 -> {
            f.fVar77 = f32(f.fVar71)
            349
        }
        3306 -> {
            f.fVar67 = f32(0.85)
            3305
        }
        3307 -> {
            if ((b(((b(((b((f.fVar71) <= (3.5))) != 0) || ((b((0.5) <= (f.fVar43))) != 0))) != 0) || ((b(((b((0.5) <= (f.fVar90))) != 0) || ((b((0.5) <= (f.fVar73))) != 0))) != 0))) != 0) 3304 else 348
        }
        3308 -> {
            if ((b(((b(((b((DAT_0012f098) <= (f.dVar75))) != 0) || ((b((f.dVar38) <= (1.2))) != 0))) != 0) || ((b((f.dVar87) <= (DAT_0012f048))) != 0))) != 0) 3302 else 3307
        }
        3309 -> {
            if ((b(((b(((b((f.dVar49) <= (-(0.35)))) != 0) || ((b((8.0) <= (f.fVar63))) != 0))) != 0) || ((b((1.0) <= (f.fVar88))) != 0))) != 0) 3291 else 3308
        }
        3310 -> {
            352
        }
        3311 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, f.fVar32, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3310
        }
        3312 -> {
            f.fVar32 = f32(0.55)
            3311
        }
        3313 -> {
            349
        }
        3314 -> {
            f.fVar77 = f32(3.2)
            3313
        }
        3315 -> {
            f.fVar67 = f32(0.55)
            3314
        }
        3316 -> {
            f.fVar77 = f32(3.5)
            3313
        }
        3317 -> {
            f.fVar67 = f32(0.55)
            3316
        }
        3318 -> {
            if ((b(((b((10.0) <= (f.fVar72))) != 0) || ((b((0.35) <= (f.fVar32))) != 0))) != 0) 3315 else 3317
        }
        3319 -> {
            if ((b((f.fVar71) <= (3.0))) != 0) 3318 else 3312
        }
        3320 -> {
            352
        }
        3321 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.5, f.fVar67, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3320
        }
        3322 -> {
            f.fVar67 = f32(0.55)
            3321
        }
        3323 -> {
            349
        }
        3324 -> {
            f.fVar77 = f32(3.9)
            3323
        }
        3325 -> {
            f.fVar67 = f32(0.55)
            3324
        }
        3326 -> {
            f.fVar77 = f32(3.5)
            3323
        }
        3327 -> {
            f.fVar67 = f32(0.85)
            3326
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep104(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3328 -> {
            if ((b(((b(((b((f.dVar38) <= (DAT_0012ee80))) != 0) || ((b((3.9) <= (f.dVar75))) != 0))) != 0) || ((b((f.fVar35) <= (DAT_0012ee90))) != 0))) != 0) 3325 else 3327
        }
        3329 -> {
            if ((b(((b(((b((f.dVar75) <= (3.8))) != 0) || ((b((f.fVar47) <= (1.0))) != 0))) != 0) || ((b((f.fVar93) <= (7.5))) != 0))) != 0) 345 else 346
        }
        3330 -> {
            f.fVar67 = f32(0.65)
            3321
        }
        3331 -> {
            345
        }
        3332 -> {
            if ((b(((b(((b(((b((f.dVar36) <= (DAT_0012ef68))) != 0) || ((b((f.dVar39) <= (DAT_0012ef68))) != 0))) != 0) || ((b(((b((3.5) <= (f.fVar71))) != 0) || ((b((f.fVar48) <= (54.0))) != 0))) != 0))) != 0) || ((b(((b(((b((3.0) <= (f.fVar37))) != 0) && ((b((3.0) <= (f.fVar40))) != 0))) != 0) && ((b((3.0) <= (f.fVar61))) != 0))) != 0))) != 0) 3331 else 3330
        }
        3333 -> {
            346
        }
        3334 -> {
            if ((b(((b((3.8) < (f.dVar75))) != 0) && ((b((1.0) < (f.fVar47))) != 0))) != 0) 3333 else 3332
        }
        3335 -> {
            if ((b((f.dVar39) <= (DAT_0012ef68))) != 0) 3329 else 3334
        }
        3336 -> {
            324
        }
        3337 -> {
            f.fVar67 = f32(0.85)
            3336
        }
        3338 -> {
            f.fVar62 = f32(3.5)
            3337
        }
        3339 -> {
            if ((b(((b((60.0) < (f.fVar48))) != 0) && ((b((7.5) < (f.fVar93))) != 0))) != 0) 3338 else 3337
        }
        3340 -> {
            if ((b(((b(((b((3.9) < (f.dVar75))) != 0) && ((b((f.fVar43) < (0.85))) != 0))) != 0) && ((b(((b((f.fVar90) < (0.85))) != 0) && ((b((f.fVar73) < (0.85))) != 0))) != 0))) != 0) 3339 else 3335
        }
        3341 -> {
            352
        }
        3342 -> {
            f.param_5 = f32(f.auVar50)
            3341
        }
        3343 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar71, f.fVar67, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3342
        }
        3344 -> {
            f.auVar50 = f32(f.param_5)
            3343
        }
        3345 -> {
            f.fVar67 = f32(0.85)
            344
        }
        3346 -> {
            f.fVar67 = f32(1.0)
            344
        }
        3347 -> {
            336
        }
        3348 -> {
            f.auVar53 = f32(f.param_5)
            3347
        }
        3349 -> {
            f.fVar67 = f32(1.0)
            3348
        }
        3350 -> {
            f.fVar77 = f32(f.fVar71)
            343
        }
        3351 -> {
            if ((b(((b((f.dVar75) < (DAT_0012f080))) != 0) && ((b(((b(((b(((b((9.0) < (f.fVar63))) != 0) && ((b((DAT_0012eef8) < (f.fVar32))) != 0))) != 0) && ((b((9.0) < (f.fVar93))) != 0))) != 0) && ((b((3.0) < (f.fVar77))) != 0))) != 0))) != 0) 3350 else 343
        }
        3352 -> {
            if ((b(((b((f.fVar71) <= (3.0))) != 0) || ((b(((b((f.fVar32) <= (DAT_0012ef38))) != 0) && ((b(((b((f.dVar38) <= (DAT_0012ee90))) != 0) || ((b((f.fVar32) <= (0.35))) != 0))) != 0))) != 0))) != 0) 3351 else 3346
        }
        3353 -> {
            if ((b(((b((f.iVar20) == (1))) != 0) || ((b(((b((f.fVar73) < (0.5))) != 0) && ((b(((b((f.fVar90) < (0.5))) != 0) && ((b(((b((f.fVar43) < (0.5))) != 0) && ((b((f.fVar77) < (f.fVar71))) != 0))) != 0))) != 0))) != 0))) != 0) 3345 else 3352
        }
        3354 -> {
            352
        }
        3355 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar77, f.fVar67, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3354
        }
        3356 -> {
            f.fVar67 = f32(1.8)
            3355
        }
        3357 -> {
            324
        }
        3358 -> {
            f.fVar67 = f32(1.0)
            3357
        }
        3359 -> {
            f.fVar62 = f32(((f32((f.fVar71) + (f.fVar77))) * (0.5)))
            3357
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep105(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3360 -> {
            f.fVar67 = f32(1.8)
            3359
        }
        3361 -> {
            if ((b(((b((2.8) <= (f.dVar75))) != 0) || ((b((4.0) <= (f.fVar77))) != 0))) != 0) 3358 else 3360
        }
        3362 -> {
            if ((b(((b((DAT_0012f038) <= (f.dVar75))) != 0) || ((b(((b((9.5) <= (f.fVar72))) != 0) || ((b((3.5) <= (f.fVar77))) != 0))) != 0))) != 0) 3361 else 3356
        }
        3363 -> {
            f.fVar67 = f32(1.0)
            3355
        }
        3364 -> {
            f.fVar77 = f32(3.5)
            3363
        }
        3365 -> {
            f.fVar77 = f32(3.0)
            3363
        }
        3366 -> {
            if ((b(((b(((b(((b((3.3) <= (f.dVar75))) != 0) || ((b((f.fVar63) <= (8.0))) != 0))) != 0) || ((b((f.dVar38) <= (DAT_0012ee90))) != 0))) != 0) || ((b((f.fVar93) <= (8.0))) != 0))) != 0) 3364 else 3365
        }
        3367 -> {
            if ((b(((b((DAT_0012f030) <= (f.dVar75))) != 0) || ((b((f.fVar48) <= (48.0))) != 0))) != 0) 3362 else 3366
        }
        3368 -> {
            342
        }
        3369 -> {
            f.fVar67 = f32(2.8)
            3368
        }
        3370 -> {
            f.fVar32 = f32(1.0)
            3369
        }
        3371 -> {
            if ((b((3.9) <= (f.dVar75))) != 0) 3370 else 3367
        }
        3372 -> {
            f.fVar77 = f32(f.fVar32)
            3355
        }
        3373 -> {
            f.fVar67 = f32(1.0)
            3372
        }
        3374 -> {
            f.fVar32 = f32(f.fVar77)
            3373
        }
        3375 -> {
            if ((b(((b(((b(((b((f.dVar38) <= (1.2))) != 0) && ((b((f.fVar93) <= (8.5))) != 0))) != 0) || ((b(((b((0.0) <= (f32((f.fVar61) - (f.fVar40))))) != 0) && ((b(((b((f.fVar37) <= (DAT_0012f070))) != 0) || ((b((kotlin.math.abs(f32((f.fVar37) - (f.fVar40)))) <= (0.5))) != 0))) != 0))) != 0))) != 0) && ((b(((b((3.5) <= (f.fVar71))) != 0) || ((b(((b(((b((f.fVar63) <= (8.0))) != 0) || ((b((f.fVar47) <= (1.5))) != 0))) != 0) || ((b((f.fVar93) <= (8.0))) != 0))) != 0))) != 0))) != 0) 3374 else 3373
        }
        3376 -> {
            f.fVar32 = f32(f.fVar71)
            3375
        }
        3377 -> {
            343
        }
        3378 -> {
            f.fVar77 = f32(3.5)
            3377
        }
        3379 -> {
            if ((b(((b((f.dVar75) <= (DAT_0012f038))) != 0) || ((b(((b((3.0) <= (f.fVar71))) != 0) || ((run { run { f.fVar77 = f32(f.fVar71); f32(f.fVar71) }; b((f.fVar47) <= (1.5)) }) != 0))) != 0))) != 0) 3378 else 3377
        }
        3380 -> {
            if ((b(((b((f.dVar87) < (DAT_0012f030))) != 0) || ((b(((b((f.dVar75) < (DAT_0012f030))) != 0) && ((b((60.0) < (f.fVar48))) != 0))) != 0))) != 0) 3379 else 3376
        }
        3381 -> {
            if ((b(((b(((b(((b((f.fVar43) <= (0.0))) != 0) || ((b((f.fVar90) <= (0.0))) != 0))) != 0) || ((b((f.fVar73) <= (0.0))) != 0))) != 0) || ((b((1.0) <= (f.fVar88))) != 0))) != 0) 3371 else 3380
        }
        3382 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, f.fVar32, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3354
        }
        3383 -> {
            f.fVar32 = f32(0.85)
            342
        }
        3384 -> {
            if ((b(((b(((b((0.5) <= (f.fVar73))) != 0) || ((b((0.5) <= (f.fVar90))) != 0))) != 0) || ((b(((b((0.5) <= (f.fVar43))) != 0) || ((b((f.fVar71) <= (f.fVar77))) != 0))) != 0))) != 0) 3381 else 3383
        }
        3385 -> {
            if ((b(((b(((b((DAT_0012ee78) <= (f.fVar43))) != 0) || ((b((DAT_0012ee78) <= (f.fVar73))) != 0))) != 0) || ((b((DAT_0012ee78) <= (f.fVar90))) != 0))) != 0) 3384 else 3353
        }
        3386 -> {
            if ((b(((b(((b((f.dVar87) <= (3.9))) != 0) || ((b((4.5) <= (f.fVar71))) != 0))) != 0) || ((b((f.dVar38) <= (0.85))) != 0))) != 0) 3385 else 3340
        }
        3387 -> {
            if ((b((f.fVar88) <= (1.5))) != 0) 3386 else 3319
        }
        3388 -> {
            f.fVar32 = f32(0.85)
            3311
        }
        3389 -> {
            352
        }
        3390 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.5, 0.8, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3389
        }
        3391 -> {
            f.param_5 = f32(f.auVar50)
            3389
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep106(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3392 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, f.fVar67, f.fVar32, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3391
        }
        3393 -> {
            f.fVar67 = f32(3.2)
            3392
        }
        3394 -> {
            f.fVar32 = f32(0.65)
            3393
        }
        3395 -> {
            f.fVar67 = f32(3.0)
            3392
        }
        3396 -> {
            f.fVar32 = f32(0.85)
            3395
        }
        3397 -> {
            if ((b(((b(((b((f.dVar36) <= (DAT_0012f0b0))) != 0) || ((b((f.fVar47) <= (2.5))) != 0))) != 0) || ((b((f.dVar39) <= (DAT_0012f0b0))) != 0))) != 0) 3394 else 3396
        }
        3398 -> {
            f.auVar50 = f32(f.param_5)
            3397
        }
        3399 -> {
            352
        }
        3400 -> {
            f.fVar66 = f32(f32(adjustment_range(f.param_2, f.param_4, f.fVar37, f.fVar40, f.fVar61, f.param_6, f.fVar68, f.fVar74, f.fVar26, f.fVar33, f.fVar34, 3.6, 1.3, f.param_14, f.param_13, f.fVar71, f.fVar42, f.fVar83, f.fVar72, f.fVar48, f.fVar25, f.fVar63, f.fVar93, f.fVar64, f.fVar46, f.iVar21, f.fVar79, f.fVar91, f.fVar80, f.fVar31, f.fVar70)))
            3399
        }
        3401 -> {
            if ((b(((b((DAT_0012f2c0) < (f.dVar49))) != 0) && ((b(((b((f.fVar72) < (10.5))) != 0) || ((b(((b((f.fVar80) < (5.0))) != 0) || ((b((f.dVar45) < (0.3))) != 0))) != 0))) != 0))) != 0) 3400 else 3398
        }
        3402 -> {
            if ((b((f.fVar69) < (DAT_0012f1a0))) != 0) 3401 else 3398
        }
        3403 -> {
            if ((b(((b((DAT_0012f030) <= (f.dVar75))) != 0) || ((b((f.fVar35) <= (1.0))) != 0))) != 0) 3390 else 3402
        }
        3404 -> {
            if ((b(((b(((b(((b((f.fVar71) <= (3.5))) != 0) || ((b((0.5) <= (f.fVar43))) != 0))) != 0) || ((b((0.5) <= (f.fVar90))) != 0))) != 0) || ((b((0.5) <= (f.fVar73))) != 0))) != 0) 3403 else 3388
        }
        3405 -> {
            if ((b(((b(((b((5.3) <= (f.dVar29))) != 0) || ((b((f.fVar35) <= (0.85))) != 0))) != 0) || ((b(((b(((b((86.0) <= (f.fVar48))) != 0) || ((b(((b((f.fVar31) <= (66.0))) != 0) || ((b((4.0) <= (f.fVar42))) != 0))) != 0))) != 0) || ((b((f.fVar25) <= (10.0))) != 0))) != 0))) != 0) 3387 else 3404
        }
        3406 -> {
            f.fVar67 = f32(3.2)
            3311
        }
        3407 -> {
            f.fVar32 = f32(1.0)
            3406
        }
        3408 -> {
            349
        }
        3409 -> {
            f.fVar77 = f32(f.fVar71)
            3408
        }
        3410 -> {
            f.fVar67 = f32(1.0)
            3409
        }
        3411 -> {
            f.fVar77 = f32(3.0)
            3408
        }
        3412 -> {
            f.fVar67 = f32(1.0)
            3411
        }
        3413 -> {
            if ((b(((b(((b((f.fVar48) <= (40.0))) != 0) || ((b(((b((f.fVar31) <= (60.0))) != 0) || ((b((3.0) <= (f.fVar71))) != 0))) != 0))) != 0) || ((b((DAT_0012ef38) <= (f.fVar32))) != 0))) != 0) 3410 else 3412
        }
        3414 -> {
            if ((b(((b((3.9) <= (f.dVar29))) != 0) || ((b((f.fVar63) <= (9.0))) != 0))) != 0) 3413 else 3407
        }
        3415 -> {
            if ((b(((b((4.5) <= (f.fVar80))) != 0) || ((b(((b(((b((f.fVar72) <= (10.0))) != 0) || ((b((f.fVar63) <= (8.0))) != 0))) != 0) || ((b((f.fVar81) <= (1.0))) != 0))) != 0))) != 0) 3405 else 3414
        }
        3416 -> {
            f.fVar32 = f32(1.0)
            3311
        }
        3417 -> {
            if ((b(((b(((b((f.fVar93) <= (8.0))) != 0) || ((b((f.dVar87) <= (3.9))) != 0))) != 0) || ((b(((b((3.5) <= (f.fVar71))) != 0) || ((b(((b((f.fVar72) <= (10.0))) != 0) || ((b((f.fVar48) <= (60.0))) != 0))) != 0))) != 0))) != 0) 3415 else 3416
        }
        3418 -> {
            349
        }
        3419 -> {
            f.fVar67 = f32(1.0)
            3418
        }
        3420 -> {
            f.fVar77 = f32(f.fVar71)
            3418
        }
        3421 -> {
            f.fVar67 = f32(0.85)
            3420
        }
        3422 -> {
            if ((b(((b(((b(((b((0.5) <= (f.fVar73))) != 0) || ((b((0.5) <= (f.fVar90))) != 0))) != 0) || ((b((0.5) <= (f.fVar43))) != 0))) != 0) || ((b((f.fVar71) <= (f.fVar77))) != 0))) != 0) 3419 else 3421
        }
        3423 -> {
            344
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep107(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3424 -> {
            f.fVar67 = f32(1.0)
            3423
        }
        3425 -> {
            if ((b(((b((f.dVar75) < (DAT_0012f048))) != 0) && ((b((DAT_0012ee88) < (f.dVar38))) != 0))) != 0) 3424 else 3422
        }
        3426 -> {
            f.fVar67 = f32(0.85)
            3418
        }
        3427 -> {
            f.fVar77 = f32(3.5)
            3426
        }
        3428 -> {
            if ((b(((b(((b((0.5) <= (f.fVar43))) != 0) || ((b((0.5) <= (f.fVar90))) != 0))) != 0) || ((run { run { f.fVar77 = f32(f.fVar71); f32(f.fVar71) }; b((0.5) <= (f.fVar73)) }) != 0))) != 0) 3427 else 3426
        }
        3429 -> {
            if ((b((f.fVar88) < (1.0))) != 0) 3425 else 3428
        }
        3430 -> {
            if ((b(((b((f.fVar48) < (48.0))) != 0) && ((b((3.9) < (f.dVar87))) != 0))) != 0) 3429 else 3417
        }
        3431 -> {
            324
        }
        3432 -> {
            f.fVar67 = f32(1.0)
            3431
        }
        3433 -> {
            f.fVar62 = f32(2.8)
            3432
        }
        3434 -> {
            if ((b(((b((f.dVar75) < (DAT_0012f038))) != 0) && ((b((readF32(f.param_1.plus(0x298))) < (2.4))) != 0))) != 0) 3433 else 3432
        }
        3435 -> {
            if ((b(((b((2.0) < (f.fVar47))) != 0) && ((b(((b(((b(((b((f.fVar71) < (3.5))) != 0) && ((b((2.5) < (f.fVar71))) != 0))) != 0) && ((b((DAT_0012f040) < (f.fVar32))) != 0))) != 0) && ((b((7.5) < (f.fVar93))) != 0))) != 0))) != 0) 3434 else 3430
        }
        3436 -> {
            f.fVar62 = f32(f.fVar71)
            3435
        }
        3437 -> {
            if ((b(((b((f.dVar87) < (3.9))) != 0) || ((b((kotlin.math.abs(f32((f.fVar65) - (f.fVar94)))) < (DAT_0012ee80))) != 0))) != 0) 3436 else 3309
        }
        3438 -> {
            f.fVar67 = f32(f.fVar71)
            3437
        }
        3439 -> {
            351
        }
        3440 -> {
            f.fVar67 = f32(1.2)
            3439
        }
        3441 -> {
            f.fVar77 = f32(f.fVar71)
            3439
        }
        3442 -> {
            f.fVar67 = f32(1.0)
            3441
        }
        3443 -> {
            341
        }
        3444 -> {
            if ((b(((b(((b((f.fVar25) <= (8.0))) != 0) || ((b(((b(((b((3.9) <= (f.dVar29))) != 0) || ((b((9.0) <= (f.fVar72))) != 0))) != 0) || ((b((f.fVar63) <= (6.0))) != 0))) != 0))) != 0) || ((b(((b((f.dVar38) <= (0.85))) != 0) || ((b((f.fVar48) <= (70.0))) != 0))) != 0))) != 0) 3443 else 3442
        }
        3445 -> {
            f.fVar77 = f32(f.fVar71)
            3439
        }
        3446 -> {
            f.fVar67 = f32(1.2)
            3445
        }
        3447 -> {
            if ((b(((b((f.fVar35) <= (1.0))) != 0) || ((b(((b((10.0) <= (f.fVar72))) != 0) || ((b((f.fVar93) <= (7.0))) != 0))) != 0))) != 0) 3444 else 3446
        }
        3448 -> {
            if ((b(((b((f.fVar71) <= (3.0))) != 0) || ((b((f.fVar77) <= (f.fVar71))) != 0))) != 0) 341 else 3447
        }
        3449 -> {
            f.fVar77 = f32(f.fVar71)
            3439
        }
        3450 -> {
            f.fVar67 = f32(1.0)
            3449
        }
        3451 -> {
            if ((b(((b(((b(((b((0.5) <= (f.fVar73))) != 0) || ((b((0.5) <= (f.fVar90))) != 0))) != 0) || ((b((0.5) <= (f.fVar43))) != 0))) != 0) || ((b((f.fVar71) <= (f.fVar77))) != 0))) != 0) 3448 else 3450
        }
        3452 -> {
            340
        }
        3453 -> {
            if ((b(((b((72.0) <= (f.fVar48))) != 0) || ((run { run { f.fVar67 = f32(4.3); f32(4.3) }; b((f.fVar93) <= (6.0)) }) != 0))) != 0) 3452 else 3451
        }
        3454 -> {
            f.fVar67 = f32(4.3)
            3453
        }
        3455 -> {
            340
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep108(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3456 -> {
            f.fVar67 = f32(4.3)
            3455
        }
        3457 -> {
            if ((b((f.fVar35) <= (0.6))) != 0) 3456 else 3454
        }
        3458 -> {
            338
        }
        3459 -> {
            if ((b(((b((4.1) < (f.dVar30))) != 0) && ((b(((b((f.dVar38) < (0.85))) != 0) && ((b((f.dVar39) < (DAT_0012ef68))) != 0))) != 0))) != 0) 3458 else 3457
        }
        3460 -> {
            340
        }
        3461 -> {
            f.fVar67 = f32(4.7)
            3460
        }
        3462 -> {
            if ((b(((b((4.5) < (f.fVar80))) != 0) && ((b((f.dVar29) < (DAT_0012f150))) != 0))) != 0) 3461 else 3457
        }
        3463 -> {
            if ((b((f.dVar38) < (0.85))) != 0) 338 else 3457
        }
        3464 -> {
            if ((b(((b((6.6) <= (f.dVar39))) != 0) || ((b((6.6) <= (f.dVar36))) != 0))) != 0) 3459 else 3463
        }
        3465 -> {
            340
        }
        3466 -> {
            f.fVar67 = f32(4.2)
            3465
        }
        3467 -> {
            if ((b(((b(((b(((b((9.0) < (f.fVar25))) != 0) && ((b((0.35) < (f.dVar38))) != 0))) != 0) && ((b((DAT_0012f160) < (f.dVar36))) != 0))) != 0) && ((b(((b((4.5) < (f.fVar80))) != 0) && ((b((0.5) < (f.fVar35))) != 0))) != 0))) != 0) 3466 else 3464
        }
        3468 -> {
            340
        }
        3469 -> {
            f.fVar67 = f32(3.5)
            3468
        }
        3470 -> {
            if ((b(((b(((b((f.fVar80) < (4.0))) != 0) && ((b((0.75) < (f.fVar47))) != 0))) != 0) && ((b(((b((60.0) < (f.fVar48))) != 0) && ((b(((b(((b((84.0) < (f.fVar31))) != 0) && ((b((f.dVar75) < (DAT_0012f030))) != 0))) != 0) && ((b((8.0) < (f.fVar25))) != 0))) != 0))) != 0))) != 0) 3469 else 3467
        }
        3471 -> {
            340
        }
        3472 -> {
            if ((b(((b(((b((f.dVar29) < (5.3))) != 0) && ((b((0.85) < (f.fVar35))) != 0))) != 0) && ((b(((b((f.fVar48) < (78.0))) != 0) && ((b(((b(((b((84.0) < (f.fVar31))) != 0) && ((b((f.fVar71) < (3.5))) != 0))) != 0) && ((run { run { f.fVar67 = f32(3.5); f32(3.5) }; b((8.0) < (f.fVar25)) }) != 0))) != 0))) != 0))) != 0) 3471 else 3470
        }
        3473 -> {
            340
        }
        3474 -> {
            f.fVar67 = f32(3.9)
            3473
        }
        3475 -> {
            if ((b(((b(((b(((b(((b((f.dVar29) < (DAT_0012f078))) != 0) && ((b((f.fVar79) < (5.5))) != 0))) != 0) && ((b((f.dVar75) < (3.9))) != 0))) != 0) && ((b(((b((DAT_0012ef70) < (f.fVar35))) != 0) && ((b((f.fVar48) < (78.0))) != 0))) != 0))) != 0) && ((b((8.5) < (f.fVar25))) != 0))) != 0) 3474 else 3472
        }
        3476 -> {
            339
        }
        3477 -> {
            if ((b((f.fVar71) < (3.5))) != 0) 3476 else 337
        }
        3478 -> {
            writeF32(f.param_1.plus(0x238), f32(f.fVar77))
            3451
        }
        3479 -> {
            f.fVar77 = f32(f.fVar67)
            3478
        }
        3480 -> {
            f.fVar67 = f32(3.5)
            340
        }
        3481 -> {
            if ((b(!((f.bVar12) != 0))) != 0) 3480 else 340
        }
        3482 -> {
            f.fVar67 = f32(4.2)
            3481
        }
        3483 -> {
            f.bVar12 = b((b((f.dVar39) < (DAT_0012f160))) != 0)
            3482
        }
        3484 -> {
            if ((b(((b((DAT_0012f160) <= (f.dVar36))) != 0) && ((run { run { f.bVar12 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar39).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012f160).isNaN())) != 0))) != 0)) }) != 0))) != 0) 3483 else 3482
        }
        3485 -> {
            f.bVar12 = b((1) != 0)
            3484
        }
        3486 -> {
            337
        }
        3487 -> {
            if ((b(((b(((b((DAT_0012f048) <= (f.dVar29))) != 0) || ((b((3.5) <= (f.fVar71))) != 0))) != 0) || ((b((f32((f.fVar64) - (f.fVar44))) <= (0.0))) != 0))) != 0) 3486 else 339
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep109(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3488 -> {
            if ((b((DAT_0012f1c0) < (f32((f.fVar64) - (f.fVar44))))) != 0) 3477 else 3487
        }
        3489 -> {
            if ((b(((b(((b(((b((f.dVar28) < (DAT_0012ee90))) != 0) && ((b((f.dVar38) < (1.2))) != 0))) != 0) || ((b(((b(((b(((b((f.fVar80) < (4.5))) != 0) && ((b((f.fVar91) < (7.0))) != 0))) != 0) || ((b((f.dVar28) < (2.3))) != 0))) != 0) && ((b((f.fVar32) < (DAT_0012ef38))) != 0))) != 0))) != 0) && ((b((f.dVar75) < (DAT_0012f098))) != 0))) != 0) 3488 else 3438
        }
        3490 -> {
            f.dVar28 = f32((f.fVar91) - (f.fVar80))
            3489
        }
        3491 -> {
            350
        }
        3492 -> {
            if ((b(((b(((b((2.5) <= (f.fVar94))) != 0) || ((b((DAT_0012f068) <= (f.fVar65))) != 0))) != 0) && ((b(((b(((b((9.0) <= (f.fVar72))) != 0) || ((b((DAT_0012f078) <= (f.dVar87))) != 0))) != 0) && ((b(((b(((b(((b((f.fVar48) <= (54.0))) != 0) || ((b((2.5) <= (f.fVar65))) != 0))) != 0) || ((b((6.0) <= (f.fVar77))) != 0))) != 0) || ((b((DAT_0012f030) <= (f.fVar94))) != 0))) != 0))) != 0))) != 0) 3491 else 3490
        }
        3493 -> {
            f.fVar65 = f32(f32((f.fVar77) - (f.fVar37)))
            3492
        }
        3494 -> {
            f.fVar94 = f32(f32((f.fVar77) - (f.fVar40)))
            3493
        }
        3495 -> {
            if ((b((2.8) < (f.dVar87))) != 0) 3494 else 350
        }
        3496 -> {
            f.fVar88 = f32(f32((f.fVar77) - (f.fVar71)))
            3495
        }
        3497 -> {
            f.dVar87 = f.fVar77
            3496
        }
        3498 -> {
            writeF32(f.param_1.plus(0x238), f32(f.fVar77))
            3497
        }
        3499 -> {
            f.fVar77 = f32(((f32((f.fVar71) + (f.fVar42))) * (0.5)))
            3498
        }
        3500 -> {
            if ((b((f.fVar77) < (f.fVar42))) != 0) 3499 else 3497
        }
        3501 -> {
            f.fVar77 = f32(readF32(f.param_1.plus(0x238)))
            3500
        }
        3502 -> {
            if ((b((f.iVar21) < (2))) != 0) 249 else 3501
        }
        3503 -> {
            f.fVar44 = f32(kotlin.math.abs(f.fVar46))
            3502
        }
        3504 -> {
            f.fVar35 = f32(f32((f.fVar80) - (f.fVar71)))
            3503
        }
        3505 -> {
            f.fVar73 = f32(f32((f.fVar71) - (f.fVar61)))
            3504
        }
        3506 -> {
            f.fVar90 = f32(f32((f.fVar71) - (f.fVar40)))
            3505
        }
        3507 -> {
            f.fVar43 = f32(f32((f.fVar71) - (f.fVar37)))
            3506
        }
        3508 -> {
            f.dVar49 = f.fVar46
            3507
        }
        3509 -> {
            f.fVar69 = f32(f32((f.fVar64) + (f.fVar46)))
            3508
        }
        3510 -> {
            if ((b((f.param_14) < (0x240))) != 0) 1709 else 3509
        }
        3511 -> {
            f.fVar81 = f32(f32((f.fVar63) - (f.fVar93)))
            3510
        }
        3512 -> {
            f.fVar84 = f32(f32((f.fVar33) - (f.fVar68)))
            3511
        }
        3513 -> {
            f.dVar52 = f.fVar68
            3512
        }
        3514 -> {
            f.fVar66 = f32(f32((f.fVar93) - (f.fVar63)))
            3513
        }
        3515 -> {
            f.dVar30 = f.fVar42
            3514
        }
        3516 -> {
            f.fVar85 = f32(kotlin.math.abs(f32((f.fVar93) - (f.fVar63))))
            3515
        }
        3517 -> {
            f.fVar62 = f32(kotlin.math.abs(f32((f.fVar33) - (f.fVar68))))
            3516
        }
        3518 -> {
            f.fVar86 = f32(f32((f.fVar26) - (f.param_6)))
            3517
        }
        3519 -> {
            f.dVar45 = f.fVar64
            3518
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep110(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3520 -> {
            f.dVar51 = f.fVar40
            3519
        }
        3521 -> {
            f.fVar32 = f32(f32((f.fVar42) - (f.fVar71)))
            3520
        }
        3522 -> {
            f.dVar39 = f.fVar63
            3521
        }
        3523 -> {
            f.dVar36 = f.fVar93
            3522
        }
        3524 -> {
            f.fVar67 = f32(f32((f.fVar83) - (f.fVar42)))
            3523
        }
        3525 -> {
            f.pjVar4 = f.param_1.plus(400)
            3524
        }
        3526 -> {
            f.dVar89 = f.fVar37
            3525
        }
        3527 -> {
            f.fVar76 = f32(f32((f.param_6) - (f.fVar37)))
            3526
        }
        3528 -> {
            f.fVar46 = f32(readF32(f.param_1.plus(0x270)))
            3527
        }
        3529 -> {
            f.fVar48 = f32(readF32(f.param_1.plus(0x1b0)))
            3528
        }
        3530 -> {
            f.fVar74 = f32(readF32(f.param_1.plus(0x184)))
            3529
        }
        3531 -> {
            f.fVar70 = f32(readF32(f.param_1.plus(0x1c)))
            3530
        }
        3532 -> {
            f.fVar61 = f32(readF32(f.param_1.plus(0x188)))
            3531
        }
        3533 -> {
            f.fVar91 = f32(readF32(f.param_1.plus(0x254)))
            3532
        }
        3534 -> {
            f.fVar33 = f32(readF32(f.param_1.plus(0x164)))
            3533
        }
        3535 -> {
            f.fVar31 = f32(readF32(f.param_1.plus(0x2c)))
            3534
        }
        3536 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x28)))
            3535
        }
        3537 -> {
            f.fVar68 = f32(readF32(f.param_1.plus(0x17c)))
            3536
        }
        3538 -> {
            f.fVar64 = f32(readF32(f.param_1.plus(0x26c)))
            3537
        }
        3539 -> {
            f.fVar63 = f32(readF32(f.param_1.plus(0x1f8)))
            3538
        }
        3540 -> {
            f.fVar25 = f32(readF32(f.param_1.plus(0x250)))
            3539
        }
        3541 -> {
            f.fVar93 = f32(readF32(f.param_1.plus(0x1fc)))
            3540
        }
        3542 -> {
            f.fVar42 = f32(readF32(f.param_1.plus(0x178)))
            3541
        }
        3543 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x180)))
            3542
        }
        3544 -> {
            139
        }
        3545 -> {
            if ((b(((b((0x480) < (f.param_14))) != 0) && ((b((f32((readF32(f.param_1.plus(0x254))) - (f.fVar79))) < (0.7))) != 0))) != 0) 3544 else 144
        }
        3546 -> {
            writeF32(f.param_1.plus(0x22c), f32(f.fVar61))
            144
        }
        3547 -> {
            writeF32(f.param_1.plus(0x230), f32(f.fVar61))
            3546
        }
        3548 -> {
            f.fVar61 = f32(f32(((((f.dVar30) + (1.0))) * (f.dVar36))))
            3547
        }
        3549 -> {
            f.dVar36 = readF32(f.param_1.plus(0x230))
            141
        }
        3550 -> {
            f.dVar30 = ((((0.85) - (f.dVar51))) * (-(0.3)))
            3549
        }
        3551 -> {
            writeI32(f.param_1.plus(0x18), 1)
            3550
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep111(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3552 -> {
            143
        }
        3553 -> {
            writeF32(f.pjVar3, f32(f.fVar61))
            3552
        }
        3554 -> {
            f.fVar61 = f32(f32(((((1.0) - (((((0.85) - (f.dVar51))) * (f.dVar30))))) * (readF32(f.pjVar3)))))
            3553
        }
        3555 -> {
            140
        }
        3556 -> {
            if ((b(((b((3.5) <= (f.fVar71))) != 0) || ((run { run { f.dVar30 = 0.25; 0.25 }; b((readF32(f.param_1.plus(0x1f8))) <= (6.0)) }) != 0))) != 0) 3555 else 3554
        }
        3557 -> {
            f.dVar30 = f.dVar36
            3554
        }
        3558 -> {
            if ((b((3.5) <= (f.fVar71))) != 0) 140 else 3554
        }
        3559 -> {
            f.dVar30 = 0.25
            3558
        }
        3560 -> {
            if ((b((readF32(f.param_1.plus(0x1fc))) <= (6.0))) != 0) 3556 else 3559
        }
        3561 -> {
            143
        }
        3562 -> {
            writeF32(f.pjVar3, f32(f.fVar61))
            3561
        }
        3563 -> {
            f.fVar61 = f32(f32(((((((((0.85) - (f.dVar51))) * (DAT_0012ef78))) + (1.0))) * (readF32(f.pjVar3)))))
            3562
        }
        3564 -> {
            if ((b(((b((5.0) <= (f.fVar42))) != 0) && ((b(((b((2.8) <= (f.dVar75))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (60.0))) != 0))) != 0))) != 0) 3563 else 3560
        }
        3565 -> {
            writeI32(f.param_1.plus(0x18), 1)
            3564
        }
        3566 -> {
            if ((b(((b((DAT_0012f040) < (f.dVar51))) != 0) || ((b((f.fVar42) < (6.0))) != 0))) != 0) 3565 else 3551
        }
        3567 -> {
            f.dVar30 = ((((0.85) - (f.dVar51))) * (f.dVar30))
            141
        }
        3568 -> {
            f.dVar36 = readF32(f.param_1.plus(0x230))
            3567
        }
        3569 -> {
            writeI32(f.param_1.plus(0x18), 1)
            3568
        }
        3570 -> {
            if ((b(((b(((b(((b((f.dVar75) <= (DAT_0012f060))) != 0) || ((b((0.25) <= (f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))))) != 0))) != 0) || ((b((DAT_0012ee88) <= (f.dVar39))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x250))) <= (9.0))) != 0))) != 0) 3566 else 3569
        }
        3571 -> {
            if ((b(((b(((b(((b(((b(((b(((b((DAT_0012f018) <= (f.dVar45))) != 0) || ((b(((b((f.fVar71) <= (3.5))) != 0) || ((b((f.dVar39) <= (1.2))) != 0))) != 0))) != 0) && ((b(((b(((b((f.dVar39) <= (1.2))) != 0) || ((b(((b((DAT_0012ee90) <= (f.dVar39))) != 0) || ((b(((b(((b((f.dVar75) <= (3.9))) != 0) && ((b((f.fVar80) <= (4.5))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (72.0))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b(((b(((b((10.0) <= (f.fVar72))) != 0) || ((b((8.1) <= (f.fVar42))) != 0))) != 0) || ((b((f.dVar29) <= (DAT_0012f150))) != 0))) != 0) || ((b((f.dVar39) <= (DAT_0012ee90))) != 0))) != 0) && ((b(((b(((b((9.0) <= (f.fVar72))) != 0) || ((b((7.0) <= (f.fVar42))) != 0))) != 0) || ((b(((b((f.dVar29) <= (DAT_0012f150))) != 0) || ((b((DAT_0012ee88) <= (f.dVar39))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b(((b(((b((f.fVar71) <= (3.5))) != 0) || ((b((8.5) <= (f.fVar72))) != 0))) != 0) || ((b((6.5) <= (f.fVar42))) != 0))) != 0) || ((b(((b((5.0) <= (f.fVar80))) != 0) || ((b((DAT_0012ee88) <= (f.dVar39))) != 0))) != 0))) != 0) && ((b(((b((f.dVar29) <= (4.8))) != 0) || ((b((f.iVar24) < (1))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((f.fVar47) <= (f.fVar34))) != 0) || ((b((9.0) <= (f.fVar72))) != 0))) != 0) || ((b(((b((f.dVar28) <= (5.3))) != 0) || ((b(((b((f.fVar71) <= (3.5))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (56.0))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((readF32(f.param_1.plus(0x1b0))) <= (60.0))) != 0) || ((b((f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))) <= (DAT_0012eef8))) != 0))) != 0) || ((b(((b((f.fVar79) <= (5.0))) != 0) && ((b(((b((f.fVar79) <= (4.5))) != 0) || ((b((f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))) <= (DAT_0012f040))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.dVar29) <= (5.8))) != 0) || ((b((9.0) <= (f.fVar42))) != 0))) != 0))) != 0) 3570 else 144
        }
        3572 -> {
            writeI32(f.param_1.plus(0x18), 1)
            144
        }
        3573 -> {
            writeF32(f.param_1.plus(0x22c), f32(f.fVar61))
            3572
        }
        3574 -> {
            writeF32(f.param_1.plus(0x230), f32(f.fVar61))
            3573
        }
        3575 -> {
            f.fVar61 = f32(f32(((((((((DAT_0012ee70) - (f.dVar51))) * (DAT_0012f250))) + (1.0))) * (readF32(f.param_1.plus(0x230))))))
            3574
        }
        3576 -> {
            if ((b((f.fVar61) < (1.0))) != 0) 3575 else 144
        }
        3577 -> {
            141
        }
        3578 -> {
            writeI32(f.param_1.plus(0x18), 1)
            3577
        }
        3579 -> {
            f.dVar30 = ((((DAT_0012ee70) - (f.dVar51))) * (-(0.3)))
            3578
        }
        3580 -> {
            f.dVar36 = readF32(f.param_1.plus(0x230))
            3579
        }
        3581 -> {
            if ((b((f.fVar61) < (1.0))) != 0) 3580 else 144
        }
        3582 -> {
            if ((b(((b((DAT_0012f040) < (f.dVar51))) != 0) || ((b((f.fVar42) < (6.0))) != 0))) != 0) 3576 else 3581
        }
        3583 -> {
            if ((b(((b(((b(((b(((b((DAT_0012f018) <= (f.dVar45))) != 0) || ((b((f.fVar71) <= (3.5))) != 0))) != 0) || ((b((f.dVar39) <= (1.2))) != 0))) != 0) && ((b(((b(((b(((b(((b(((b(((b((f.dVar39) <= (1.2))) != 0) || ((b((DAT_0012ee90) <= (f.dVar39))) != 0))) != 0) || ((b(((b((f.dVar75) <= (3.9))) != 0) && ((b((f.fVar80) <= (4.5))) != 0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (72.0))) != 0))) != 0) && ((b(((b(((b((10.0) <= (f.fVar72))) != 0) || ((b((8.1) <= (f.fVar42))) != 0))) != 0) || ((b(((b((f.dVar29) <= (DAT_0012f150))) != 0) || ((b((f.dVar39) <= (DAT_0012ee90))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b(((b((9.0) <= (f.fVar72))) != 0) || ((b((7.0) <= (f.fVar42))) != 0))) != 0) || ((b((f.dVar29) <= (DAT_0012f150))) != 0))) != 0) || ((b((DAT_0012ee88) <= (f.dVar39))) != 0))) != 0))) != 0) && ((b(((b(((b((f.fVar71) <= (3.5))) != 0) || ((b((8.0) <= (f.fVar72))) != 0))) != 0) || ((b(((b((6.5) <= (f.fVar42))) != 0) || ((b(((b((5.0) <= (f.fVar80))) != 0) || ((b((1.5) <= (f32((f.fVar42) - (f.fVar80))))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b(((b((readF32(f.param_1.plus(0x1b0))) <= (60.0))) != 0) || ((b((f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))) <= (DAT_0012eef8))) != 0))) != 0) || ((b(((b((f.fVar79) <= (5.0))) != 0) && ((b(((b((f.fVar79) <= (4.5))) != 0) || ((b((f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))) <= (DAT_0012f040))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.dVar29) <= (5.8))) != 0) || ((b((9.0) <= (f.fVar42))) != 0))) != 0))) != 0))) != 0) 3582 else 144
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep112(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3584 -> {
            if ((b(((b((f.dVar51) < (0.7))) != 0) || ((b((0.7) <= (f32((f.fVar42) - (f.fVar79))))) != 0))) != 0) 3571 else 3583
        }
        3585 -> {
            f.dVar45 = f32((f.fVar80) + (f32((f.fVar42) - (f32((f.fVar79) + (f.fVar79))))))
            3584
        }
        3586 -> {
            f.dVar39 = f32((f.fVar42) - (f.fVar80))
            3585
        }
        3587 -> {
            f.fVar42 = f32(readF32(f.param_1.plus(0x254)))
            3586
        }
        3588 -> {
            if ((b((readI32(f.param_1.plus(0x18))) == (0))) != 0) 3587 else 144
        }
        3589 -> {
            if ((b((0x480) < (f.param_14))) != 0) 139 else 144
        }
        3590 -> {
            if ((b((0.7) <= (f.dVar51))) != 0) 3545 else 3589
        }
        3591 -> {
            142
        }
        3592 -> {
            if ((b(((b((f.fVar47) <= (1.0))) != 0) || ((b(((b(((b(((b(((b((readF32(f.param_1.plus(0x1fc))) <= (6.0))) != 0) || ((b((f.fVar80) <= (3.5))) != 0))) != 0) || ((b((f.fVar72) <= (9.0))) != 0))) != 0) || ((b(((b((2.5) <= (f.fVar71))) != 0) || ((b((72.0) <= (f.fVar61))) != 0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (6.0))) != 0))) != 0))) != 0) 3591 else 144
        }
        3593 -> {
            142
        }
        3594 -> {
            if ((b(((b(((b(((b((f.fVar80) <= (3.5))) != 0) || ((b((f.fVar72) <= (9.0))) != 0))) != 0) || ((b((2.5) <= (f.fVar71))) != 0))) != 0) || ((b((72.0) <= (f.fVar61))) != 0))) != 0) 3593 else 144
        }
        3595 -> {
            if ((b(((b((readF32(f.param_1.plus(0x1fc))) <= (7.0))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (7.0))) != 0))) != 0) 3592 else 3594
        }
        3596 -> {
            writeF32(f.pjVar2, f32(f.fVar61))
            144
        }
        3597 -> {
            writeF32(f.pjVar3, f32(f.fVar61))
            143
        }
        3598 -> {
            f.fVar61 = f32(f32(((((((((((5.0) - (f.fVar80))) * (f.dVar30))) / (5.0))) + (1.0))) * (readF32(f.param_1.plus(0x230))))))
            3597
        }
        3599 -> {
            f.dVar30 = -(0.15)
            3598
        }
        3600 -> {
            if ((f.bVar12) != 0) 3599 else 3598
        }
        3601 -> {
            f.dVar30 = DAT_0012f020
            3600
        }
        3602 -> {
            writeI32(f.param_1.plus(0x18), 1)
            3601
        }
        3603 -> {
            f.bVar12 = b((b((DAT_0012f048) <= (f.dVar29))) != 0)
            3602
        }
        3604 -> {
            141
        }
        3605 -> {
            f.dVar30 = ((((f.dVar30) * (((5.0) - (f.fVar80))))) / (-(5.0)))
            3604
        }
        3606 -> {
            f.dVar36 = readF32(f.param_1.plus(0x230))
            3605
        }
        3607 -> {
            writeI32(f.param_1.plus(0x18), 1)
            3606
        }
        3608 -> {
            f.dVar30 = 0.25
            3607
        }
        3609 -> {
            if ((b((f.dVar38) <= (DAT_0012ef60))) != 0) 3608 else 3607
        }
        3610 -> {
            f.dVar30 = 0.15
            3609
        }
        3611 -> {
            if ((b(((b((f.dVar75) < (3.9))) != 0) && ((b(((b((f.dVar28) < (4.6))) != 0) || ((b((readF32(f.param_1.plus(0x254))) < (DAT_0012f160))) != 0))) != 0))) != 0) 3610 else 3603
        }
        3612 -> {
            if ((b(((b((f.dVar29) <= (5.8))) != 0) || ((b((9.0) <= (readF32(f.param_1.plus(0x254))))) != 0))) != 0) 3611 else 144
        }
        3613 -> {
            if ((b((0.7) < (f.dVar38))) != 0) 3595 else 142
        }
        3614 -> {
            144
        }
        3615 -> {
            if ((b(((b(((b((60.0) < (f.fVar61))) != 0) && ((b((DAT_0012eef8) < (f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))))) != 0))) != 0) && ((b(((b((5.0) < (f.fVar79))) != 0) || ((b(((b((4.5) < (f.fVar79))) != 0) && ((b((DAT_0012f040) < (f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))))) != 0))) != 0))) != 0))) != 0) 3614 else 3613
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep113(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3616 -> {
            f.fVar61 = f32(readF32(f.param_1.plus(0x1b0)))
            3615
        }
        3617 -> {
            if ((b(((b(((b((f.param_14) < (0x5a1))) != 0) || ((b((4.5) <= (f.fVar80))) != 0))) != 0) || ((b(((b((readI32(f.param_1.plus(0x18))) != (0))) != 0) || ((b(((b(((b((5.0) <= (f.fVar79))) != 0) && ((b((3.9) <= (f.dVar29))) != 0))) != 0) || ((b((f.dVar51) < (0.7))) != 0))) != 0))) != 0))) != 0) 3590 else 3616
        }
        3618 -> {
            f.dVar30 = DAT_0012f020
            3617
        }
        3619 -> {
            f.dVar36 = DAT_0012f040
            3618
        }
        3620 -> {
            129
        }
        3621 -> {
            if ((b(((b(((b((readF32(f.param_1.plus(0x1fc))) <= (6.0))) != 0) && ((b((readF32(f.param_1.plus(0x1f8))) <= (6.0))) != 0))) != 0) || ((b(((b((10.0) <= (f.fVar72))) != 0) || ((b(((b(((b((f.dVar28) <= (5.3))) != 0) || ((b((f.fVar71) <= (3.5))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (60.0))) != 0))) != 0))) != 0))) != 0) 3620 else 138
        }
        3622 -> {
            134
        }
        3623 -> {
            if ((b(((b((13.0) < (f.fVar72))) != 0) && ((b((f32((readF32(f.param_1.plus(0x250))) / (f.fVar72))) < (1.2))) != 0))) != 0) 3622 else 138
        }
        3624 -> {
            if ((b(((b(((b((readF32(f.param_1.plus(0x1fc))) <= (7.0))) != 0) && ((b((readF32(f.param_1.plus(0x1f8))) <= (7.0))) != 0))) != 0) || ((b(((b((60.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0) || ((b(((b(((b((4.0) <= (f.fVar71))) != 0) || ((b((f.fVar71) <= (3.5))) != 0))) != 0) || ((b((f.iVar24) != (1))) != 0))) != 0))) != 0))) != 0) 3621 else 3623
        }
        3625 -> {
            writeF32(f.pjVar2, f32(f.fVar42))
            138
        }
        3626 -> {
            f.fVar42 = f32(f32((f.fVar42) * (f.fVar25)))
            3625
        }
        3627 -> {
            f.fVar42 = f32(((f32((f32((f.fVar67) * (f.fVar42))) / (f.fVar76))) + (1.0)))
            3626
        }
        3628 -> {
            f.fVar25 = f32(readF32(f.pjVar3))
            3627
        }
        3629 -> {
            f.fVar42 = f32(-(2.0))
            132
        }
        3630 -> {
            134
        }
        3631 -> {
            if ((b(((b(((b(((b((readF32(f.param_1.plus(0x298))) < (DAT_0012f068))) != 0) || ((b((0.75) <= (f.fVar47))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (60.0))) != 0))) != 0) || ((b((0.3) <= (f.dVar30))) != 0))) != 0) 3630 else 131
        }
        3632 -> {
            134
        }
        3633 -> {
            137
        }
        3634 -> {
            f.fVar42 = f32(readF32(f.pjVar3))
            3633
        }
        3635 -> {
            f.dVar30 = ((f.dVar30) * (DAT_0012f178))
            3634
        }
        3636 -> {
            if ((b(((b(((b((0.6) < (f.dVar38))) != 0) && ((b(((b((7.0) < (readF32(f.param_1.plus(0x1fc))))) != 0) || ((b((7.0) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0))) != 0) && ((b(((b((f.fVar67) < (0.25))) != 0) && ((b(((b((f.fVar71) < (4.5))) != 0) && ((b((readF32(f.param_1.plus(0x1b0))) < (60.0))) != 0))) != 0))) != 0))) != 0) 3635 else 3632
        }
        3637 -> {
            132
        }
        3638 -> {
            f.fVar42 = f32(-(3.0))
            3637
        }
        3639 -> {
            133
        }
        3640 -> {
            if ((b(((b(((b(((b((0.6) < (f.dVar38))) != 0) && ((b((f.fVar72) < (10.0))) != 0))) != 0) && ((b((5.3) < (f.dVar28))) != 0))) != 0) && ((b(((b((3.9) < (f.dVar75))) != 0) && ((b((60.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0))) != 0) 3639 else 3638
        }
        3641 -> {
            if ((b((f.iVar24) != (1))) != 0) 3640 else 3636
        }
        3642 -> {
            if ((b(((b(((b((f.fVar79) <= (5.0))) != 0) || ((b((f.fVar71) <= (3.5))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x1b0))) <= (72.0))) != 0) || ((b(((b((f.dVar30) <= (DAT_0012eef8))) != 0) || ((b((readF32(f.param_1.plus(0x250))) <= (8.0))) != 0))) != 0))) != 0))) != 0) 3641 else 3632
        }
        3643 -> {
            131
        }
        3644 -> {
            if ((b((0.3) < (f.dVar30))) != 0) 3643 else 3642
        }
        3645 -> {
            if ((b((f.fVar67) <= (f.fVar34))) != 0) 3644 else 3632
        }
        3646 -> {
            135
        }
        3647 -> {
            if ((b((1.0) < (f.fVar67))) != 0) 3646 else 3645
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep114(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3648 -> {
            if ((b((0xa1f) < (f.iVar5))) != 0) 130 else 3631
        }
        3649 -> {
            134
        }
        3650 -> {
            135
        }
        3651 -> {
            if ((b((0.7) < (f.dVar30))) != 0) 3650 else 3649
        }
        3652 -> {
            130
        }
        3653 -> {
            if ((b(((b(((b(((b((0x7df) < (f.iVar5))) != 0) || ((b((f.fVar79) <= (6.0))) != 0))) != 0) || ((b((f.fVar67) <= (f.fVar34))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x250))) <= (11.0))) != 0))) != 0) 3652 else 3651
        }
        3654 -> {
            if ((b((f.iVar20) != (1))) != 0) 3653 else 3648
        }
        3655 -> {
            134
        }
        3656 -> {
            if ((b(((b(((b(((b((7.1) < (f.dVar28))) != 0) && ((b((f.fVar71) < (4.5))) != 0))) != 0) && ((b(((b((3.5) < (f.fVar71))) != 0) && ((b(((b((DAT_0012ee88) < (f.dVar38))) != 0) && ((b((12.0) < (readF32(f.param_1.plus(0x250))))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.iVar5) < (0xc60))) != 0) && ((b((readF32(f.param_1.plus(0x1b0))) < (48.0))) != 0))) != 0))) != 0) 3655 else 3654
        }
        3657 -> {
            f.fVar25 = f32(readF32(f.pjVar3))
            3626
        }
        3658 -> {
            f.fVar42 = f32(((1.0) - (f32((f.fVar67) / (f.fVar76)))))
            3657
        }
        3659 -> {
            136
        }
        3660 -> {
            f.dVar30 = ((f.dVar30) * (-(1.5)))
            3659
        }
        3661 -> {
            if ((b(((b(((b((9.5) < (f.fVar72))) != 0) && ((b((f.fVar37) < (DAT_0012f070))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x28))) < (DAT_0012f070))) != 0) && ((b(((b((42.0) < (readF32(f.param_1.plus(0x1b0))))) != 0) && ((b((readF32(f.param_1.plus(0x188))) < (DAT_0012f070))) != 0))) != 0))) != 0))) != 0) 133 else 134
        }
        3662 -> {
            if ((b(((b(((b(((b((f.dVar28) <= (5.1))) != 0) || ((b((3.5) <= (f.fVar71))) != 0))) != 0) || ((b(((b((f.dVar75) <= (DAT_0012f130))) != 0) || ((b(((b(((b((f.dVar38) <= (1.2))) != 0) || ((b((readF32(f.param_1.plus(0x250))) <= (12.0))) != 0))) != 0) || ((b((0x7df) < (f.iVar5))) != 0))) != 0))) != 0))) != 0) || ((b((60.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) 3656 else 3661
        }
        3663 -> {
            137
        }
        3664 -> {
            f.dVar30 = ((f.dVar30) * (-(0.3)))
            3663
        }
        3665 -> {
            f.fVar42 = f32(readF32(f.pjVar3))
            3664
        }
        3666 -> {
            if ((b(((b(((b((6.0) < (f.fVar79))) != 0) && ((b(((b(((b((f.fVar34) < (f.fVar67))) != 0) && ((b((f.dVar75) < (3.9))) != 0))) != 0) && ((b((3.0) < (f.fVar71))) != 0))) != 0))) != 0) && ((b(((b((1.5) < (f.fVar47))) != 0) && ((b((13.0) < (readF32(f.param_1.plus(0x250))))) != 0))) != 0))) != 0) 3665 else 3662
        }
        3667 -> {
            f.fVar42 = f32(f32(((((((f.dVar30) / (f.fVar76))) + (1.0))) * (f.fVar42))))
            3625
        }
        3668 -> {
            f.fVar42 = f32(readF32(f.pjVar3))
            137
        }
        3669 -> {
            f.dVar30 = ((f.dVar30) * (-(0.5)))
            136
        }
        3670 -> {
            134
        }
        3671 -> {
            if ((b(((b(((b(((b((f.fVar34) < (f.fVar67))) != 0) && ((b((readF32(f.param_1.plus(0x298))) < (3.0))) != 0))) != 0) && ((b((f.fVar47) < (1.0))) != 0))) != 0) && ((b((42.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) 3670 else 135
        }
        3672 -> {
            138
        }
        3673 -> {
            if ((b(((b(((b((DAT_0012f050) < (f.dVar75))) != 0) && ((b((DAT_0012ee90) < (f.dVar38))) != 0))) != 0) && ((b(((b(((b((6.5) < (readF32(f.param_1.plus(0x1fc))))) != 0) || ((b((6.5) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x1b0))) < (60.0))) != 0))) != 0))) != 0) 3672 else 3671
        }
        3674 -> {
            if ((b(((b((f.dVar28) <= (6.8))) != 0) || ((b(((b((f.dVar30) <= (0.3))) != 0) && ((b((f.fVar47) <= (1.5))) != 0))) != 0))) != 0) 3666 else 3673
        }
        3675 -> {
            if ((b(((b((f.dVar38) <= (DAT_0012ee90))) != 0) || ((b(((b(((b(((b(((b((readF32(f.param_1.plus(0x1fc))) <= (7.5))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (7.5))) != 0))) != 0) || ((b((72.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) || ((b(((b((DAT_0012f060) <= (f.dVar75))) != 0) || ((b((f.dVar75) <= (DAT_0012f038))) != 0))) != 0))) != 0) || ((b((f.fVar72) <= (11.0))) != 0))) != 0))) != 0) 3674 else 138
        }
        3676 -> {
            if ((b((0.6) < (f.dVar38))) != 0) 3624 else 129
        }
        3677 -> {
            138
        }
        3678 -> {
            if ((b(((b(((b(((b(((b(((b((4.5) <= (f.fVar71))) != 0) && ((b((f.iVar20) != (0))) != 0))) != 0) && ((b((f.fVar67) <= (0.3))) != 0))) != 0) || ((run { run { f.iVar5 = readI32(f.param_1.plus(0x24c)); readI32(f.param_1.plus(0x24c)) }; b(((b((((f.param_14) - (f.iVar5))) < (0x121))) != 0) || ((b((f.fVar67) <= (0.0))) != 0)) }) != 0))) != 0) || ((run { run { f.dVar30 = f.fVar67; f.fVar67 }; b(((b((f.iVar5) < (0x480))) != 0) && ((b(((b((f.dVar30) < (0.35))) != 0) && ((b((1.5) < (f32((readF32(f.param_1.plus(0x250))) / (f.fVar72))))) != 0))) != 0)) }) != 0))) != 0) || ((b(((b(((b((5.5) < (f.fVar79))) != 0) && ((b(((b(((b((3.9) < (f.dVar75))) != 0) && ((b((f.iVar20) == (1))) != 0))) != 0) && ((b((60.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0))) != 0) || ((b(((b(((b(((b(((b((f.fVar71) < (3.5))) != 0) && ((b((1.2) < (f.dVar38))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x1b0))) < (48.0))) != 0) && ((b(((b((DAT_0012ee90) < (f.fVar37))) != 0) && ((b((DAT_0012ee90) < (readF32(f.param_1.plus(0x28))))) != 0))) != 0))) != 0))) != 0) && ((b((DAT_0012ee90) < (readF32(f.param_1.plus(0x188))))) != 0))) != 0) || ((b(((b(((b(((b(((b((0.7) < (f.dVar38))) != 0) && ((b((7.0) < (readF32(f.param_1.plus(0x1fc))))) != 0))) != 0) && ((b((7.0) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) && ((b(((b((f.fVar67) < (0.25))) != 0) && ((b((f.dVar75) < (2.4))) != 0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x1b0))) < (72.0))) != 0))) != 0))) != 0))) != 0))) != 0) 3677 else 3676
        }
        3679 -> {
            f.dVar28 = f.fVar79
            3678
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep115(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3680 -> {
            127
        }
        3681 -> {
            if ((b(((b((f.fVar79) < (5.0))) != 0) && ((b((readF32(f.param_1.plus(0x14))) < (2.8))) != 0))) != 0) 3680 else 3679
        }
        3682 -> {
            128
        }
        3683 -> {
            f.fVar37 = f32(f32(((f.fVar42) * (DAT_0012ef70))))
            3682
        }
        3684 -> {
            f.fVar42 = f32(f32((f32((f.fVar80) + (f.fVar42))) * (f.fVar34)))
            3683
        }
        3685 -> {
            f.fVar42 = f32(((f32((f.fVar42) + (f.param_4))) / (3.0)))
            3683
        }
        3686 -> {
            if ((b((f.fVar37) <= (f.param_4))) != 0) 3684 else 3685
        }
        3687 -> {
            f.fVar42 = f32(f32((readF32(f.param_1.plus(0x298))) + (f.fVar37)))
            3686
        }
        3688 -> {
            if ((b((readF32(f.param_1.plus(0x298))) < (f.fVar37))) != 0) 3687 else 3679
        }
        3689 -> {
            f.param_6 = f32(f.fVar37)
            3688
        }
        3690 -> {
            writeF32(f.param_1.plus(0x158), f32(f.fVar37))
            3689
        }
        3691 -> {
            writeF32(f.param_1.plus(0x24), f32(f.fVar37))
            3690
        }
        3692 -> {
            f.fVar37 = f32(((((f.fVar79) * (((11.0) - (f.fVar79))))) / (10.0)))
            3691
        }
        3693 -> {
            f.fVar37 = f32(f32((f.fVar80) * (f.fVar34)))
            3691
        }
        3694 -> {
            if ((b(((b(((b((f.param_14) < (7))) != 0) || ((b((f.fVar79) <= (7.0))) != 0))) != 0) || ((b((f.fVar80) <= (0.0))) != 0))) != 0) 3692 else 3693
        }
        3695 -> {
            if ((b(((b(((b((f.fVar72) < (7.5))) != 0) && ((b((readF32(f.param_1.plus(0x254))) < (7.0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x250))) < (9.5))) != 0))) != 0) 3694 else 3679
        }
        3696 -> {
            if ((b((f.fVar79) < (5.0))) != 0) 127 else 3679
        }
        3697 -> {
            if ((b((2.8) <= (readF32(f.param_1.plus(0x27c))))) != 0) 3681 else 3696
        }
        3698 -> {
            if ((f.bVar12) != 0) 3697 else 3679
        }
        3699 -> {
            128
        }
        3700 -> {
            f.fVar37 = f32(f32((f32((f.fVar37) + (f.fVar42))) * (f.fVar34)))
            3699
        }
        3701 -> {
            if ((b((f.fVar42) < (f.fVar37))) != 0) 3700 else 3679
        }
        3702 -> {
            f.param_6 = f32(f.fVar37)
            3701
        }
        3703 -> {
            writeF32(f.param_1.plus(0x158), f32(f.fVar37))
            3702
        }
        3704 -> {
            writeF32(f.param_1.plus(0x24), f32(f.fVar37))
            3703
        }
        3705 -> {
            f.fVar37 = f32(((((f.fVar79) * (((11.0) - (f.fVar79))))) / (10.0)))
            3704
        }
        3706 -> {
            f.param_6 = f32(f.fVar37)
            3679
        }
        3707 -> {
            writeF32(f.param_1.plus(0x158), f32(f.fVar37))
            3706
        }
        3708 -> {
            writeF32(f.param_1.plus(0x24), f32(f.fVar37))
            3707
        }
        3709 -> {
            f.fVar37 = f32(f32((f.fVar37) + (f.fVar34)))
            128
        }
        3710 -> {
            if ((b(((b((f.fVar42) < (2.5))) != 0) && ((b((9.0) < (readF32(f.param_1.plus(0x1fc))))) != 0))) != 0) 3709 else 128
        }
        3711 -> {
            f.fVar37 = f32(f32((f32((f.fVar37) + (f.fVar42))) * (f.fVar34)))
            3710
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep116(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3712 -> {
            f.fVar37 = f32(((f32((f32((f.fVar37) + (f.fVar42))) + (f.param_4))) / (3.0)))
            128
        }
        3713 -> {
            if ((b((f.fVar37) <= (f.param_4))) != 0) 3711 else 3712
        }
        3714 -> {
            if ((b((f.fVar42) < (f.fVar37))) != 0) 3713 else 3679
        }
        3715 -> {
            f.param_6 = f32(f.fVar37)
            3714
        }
        3716 -> {
            writeF32(f.param_1.plus(0x158), f32(f.fVar37))
            3715
        }
        3717 -> {
            writeF32(f.param_1.plus(0x24), f32(f.fVar37))
            3716
        }
        3718 -> {
            f.fVar37 = f32(f32((f.fVar80) * (f.fVar34)))
            3717
        }
        3719 -> {
            if ((b(((b(((b((f.param_14) < (7))) != 0) || ((b((f.fVar79) <= (6.0))) != 0))) != 0) || ((b((f.fVar80) <= (0.0))) != 0))) != 0) 3705 else 3718
        }
        3720 -> {
            if ((b(((b(!((f.bVar14) != 0))) != 0) || ((run { run { f.fVar42 = f32(readF32(f.param_1.plus(0x19c))); f32(readF32(f.param_1.plus(0x19c))) }; b((3.0) <= (f.fVar42)) }) != 0))) != 0) 3698 else 3719
        }
        3721 -> {
            writeF32(f.pjVar2, f32(f.fVar42))
            3720
        }
        3722 -> {
            writeF32(f.pjVar3, f32(f.fVar42))
            3721
        }
        3723 -> {
            f.fVar34 = f32(0.5)
            3722
        }
        3724 -> {
            f.fVar42 = f32(f32(((((((((((f.fVar32) + (0.0))) * (DAT_0012f248))) + (((((f32((f32((f32((f32((f.fVar31) + (f.fVar34))) + (f.fVar42))) + (f.fVar70))) + (f.fVar25))) + (0.0))) * (DAT_0012f178))))) + (1.0))) * (readF32(f.pjVar3)))))
            3723
        }
        3725 -> {
            f.fVar25 = f32(f32(((1.0) / (((f.dVar28) + (1.0))))))
            3724
        }
        3726 -> {
            writeI32(f.param_1.plus(0xc), 1)
            3725
        }
        3727 -> {
            f.iVar24 = 1
            3726
        }
        3728 -> {
            f.dVar28 = kotlin.math.exp(((f.dVar30) + (DAT_0012f0a0)))
            3727
        }
        3729 -> {
            if ((b(((b(((b(((b((f.fVar40) < (2.5))) != 0) && ((b((readF32(f.param_1.plus(0x1f8))) < (7.0))) != 0))) != 0) && ((run { run { f.fVar25 = f32(0.0); f32(0.0) }; b((13.0) < (f.fVar33)) }) != 0))) != 0) && ((run { run { f.fVar25 = f32(f.fVar46); f32(f.fVar46) }; b((1.0) < (f.fVar40)) }) != 0))) != 0) 3728 else 3724
        }
        3730 -> {
            f.fVar25 = f32(f.fVar46)
            3729
        }
        3731 -> {
            f.fVar46 = f32(0.0)
            3730
        }
        3732 -> {
            f.fVar25 = f32(f32(((1.0) / (((f.dVar28) + (1.0))))))
            3724
        }
        3733 -> {
            writeI32(f.param_1.plus(0xc), 1)
            3732
        }
        3734 -> {
            f.iVar24 = 1
            3733
        }
        3735 -> {
            f.dVar28 = kotlin.math.exp(((f.dVar30) + (-(4.5))))
            3734
        }
        3736 -> {
            if ((b(((b(((b((2.8) <= (f.dVar30))) != 0) || ((b((7.5) <= (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) || ((b(((b(((b((8.0) <= (f.fVar33))) != 0) || ((b(((b((11.2) <= (f.dVar28))) != 0) || ((b((f.fVar40) <= (1.0))) != 0))) != 0))) != 0) && ((b(((b((1.5) <= (f.fVar25))) != 0) || ((b((13.0) <= (f.fVar33))) != 0))) != 0))) != 0))) != 0) 3731 else 3735
        }
        3737 -> {
            f.dVar30 = f.fVar40
            3736
        }
        3738 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x19c)))
            3737
        }
        3739 -> {
            f.fVar25 = f32(((1.0) / (((f.fVar25) + (1.0)))))
            3724
        }
        3740 -> {
            writeI32(f.param_1.plus(0xc), 1)
            3739
        }
        3741 -> {
            f.iVar24 = 1
            3740
        }
        3742 -> {
            f.fVar25 = f32(kotlin.math.exp(((f.fVar33) + (-(6.0)))))
            3741
        }
        3743 -> {
            if ((b((5.0) <= (f.fVar33))) != 0) 3738 else 3742
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep117(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3744 -> {
            f.fVar33 = f32(readF32(f.param_1.plus(0x250)))
            3743
        }
        3745 -> {
            f.fVar32 = f32(0.0)
            126
        }
        3746 -> {
            126
        }
        3747 -> {
            writeI32(f.param_1.plus(0xc), 1)
            3746
        }
        3748 -> {
            f.fVar32 = f32(((1.0) / (((f.fVar32) + (1.0)))))
            3747
        }
        3749 -> {
            f.iVar24 = 1
            3748
        }
        3750 -> {
            f.fVar32 = f32(kotlin.math.exp(((12.0) - (f.param_10))))
            3749
        }
        3751 -> {
            if ((b((f.fVar32) <= (readF32(f.param_1.plus(0x298))))) != 0) 3750 else 125
        }
        3752 -> {
            f.fVar32 = f32(readF32(f.param_1.plus(0x19c)))
            3751
        }
        3753 -> {
            125
        }
        3754 -> {
            if ((b(((b((readF32(f.param_1.plus(0x250))) <= (15.0))) != 0) || ((b((readF32(f.param_1.plus(0x1fc))) <= (8.0))) != 0))) != 0) 3753 else 3752
        }
        3755 -> {
            if ((b(((b(((b(!((f.bVar12) != 0))) != 0) || ((run { run { f.fVar32 = f32(readF32(f.param_1.plus(0x19c))); f32(readF32(f.param_1.plus(0x19c))) }; b((f.fVar32) <= (3.0)) }) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1fc))) <= (9.0))) != 0))) != 0) 3754 else 3751
        }
        3756 -> {
            if ((b((12.0) < (readF32(f.param_1.plus(0x10))))) != 0) 3755 else 125
        }
        3757 -> {
            f.fVar70 = f32(0.0)
            3756
        }
        3758 -> {
            f.fVar32 = f32(0.0)
            126
        }
        3759 -> {
            f.fVar70 = f32(f32(((1.0) / (((f.dVar30) + (1.0))))))
            3758
        }
        3760 -> {
            writeI32(f.param_1.plus(0xc), 1)
            3759
        }
        3761 -> {
            f.iVar24 = 1
            3760
        }
        3762 -> {
            f.dVar30 = kotlin.math.exp(((f.dVar30) + (-(11.5))))
            3761
        }
        3763 -> {
            if ((b(((b(((b((11.2) <= (f.dVar30))) != 0) || ((b((6.0) <= (readF32(f.param_1.plus(0x250))))) != 0))) != 0) || ((b((3.5) <= (readF32(f.param_1.plus(0x19c))))) != 0))) != 0) 3757 else 3762
        }
        3764 -> {
            f.dVar30 = readF32(f.param_1.plus(0x10))
            3763
        }
        3765 -> {
            writeI32(f.param_1.plus(0xc), 1)
            3764
        }
        3766 -> {
            f.fVar42 = f32(((f.fVar42) / (((f.fVar70) + (1.0)))))
            3765
        }
        3767 -> {
            f.iVar24 = 1
            3766
        }
        3768 -> {
            f.fVar42 = f32(2.0)
            3767
        }
        3769 -> {
            f.fVar70 = f32(kotlin.math.exp(f.fVar42))
            3768
        }
        3770 -> {
            f.fVar42 = f32(1.0)
            3767
        }
        3771 -> {
            f.fVar70 = f32(kotlin.math.exp(f.fVar42))
            3770
        }
        3772 -> {
            if ((b(((b(((b((3.9) <= (f.fVar70))) != 0) || ((b((3.9) <= (f.fVar32))) != 0))) != 0) || ((b(((b((60.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0) && ((b((readF32(f.param_1.plus(0x1f8))) <= (9.0))) != 0))) != 0))) != 0) 3769 else 3771
        }
        3773 -> {
            writeI32(f.param_1.plus(0xc), 1)
            3764
        }
        3774 -> {
            f.fVar42 = f32(((1.0) / (((f.fVar42) + (1.0)))))
            3773
        }
        3775 -> {
            f.iVar24 = 1
            3774
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep118(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3776 -> {
            f.fVar42 = f32(kotlin.math.exp(f.fVar42))
            3775
        }
        3777 -> {
            if ((b((readF32(f.param_1.plus(0x250))) <= (13.0))) != 0) 3772 else 3776
        }
        3778 -> {
            f.fVar42 = f32(f32((f.fVar70) - (f.fVar32)))
            3777
        }
        3779 -> {
            if ((b(((b(((b(((b(((f.bVar12) != 0) && ((run { run { f.fVar70 = f32(readF32(f.param_1.plus(0x298))); f32(readF32(f.param_1.plus(0x298))) }; b((2.8) < (f.fVar70)) }) != 0))) != 0) && ((run { run { f.fVar32 = f32(readF32(f.param_1.plus(0x19c))); f32(readF32(f.param_1.plus(0x19c))) }; b((f.fVar70) < (((f.fVar32) + (-(0.3))))) }) != 0))) != 0) && ((b(((b((4.5) < (f.fVar70))) != 0) || ((b((readF32(f.param_1.plus(0x250))) < (15.0))) != 0))) != 0))) != 0) && ((b(((b((f.dVar29) <= (5.8))) != 0) || ((b((9.0) <= (readF32(f.param_1.plus(0x254))))) != 0))) != 0))) != 0) 3778 else 3764
        }
        3780 -> {
            f.fVar42 = f32(0.0)
            3779
        }
        3781 -> {
            124
        }
        3782 -> {
            f.fVar31 = f32(((1.0) / (((f.fVar42) + (1.0)))))
            3781
        }
        3783 -> {
            f.fVar42 = f32(kotlin.math.exp(f32((f.fVar42) - (readF32(f.param_1.plus(0x298))))))
            3782
        }
        3784 -> {
            if ((b(((b(((b((DAT_0012ee78) < (f.fVar70))) != 0) && ((b((0x240) < (f.param_14))) != 0))) != 0) && ((b((0.3) < (f32((f.fVar70) / (f.fVar42))))) != 0))) != 0) 3783 else 3780
        }
        3785 -> {
            f.fVar70 = f32(f32((readF32(f.param_1.plus(0x298))) - (f.fVar42)))
            3784
        }
        3786 -> {
            if ((b((f.fVar42) < (3.9))) != 0) 3785 else 3780
        }
        3787 -> {
            f.fVar31 = f32(0.0)
            3786
        }
        3788 -> {
            f.fVar42 = f32(readF32(f.param_1.plus(0x19c)))
            3787
        }
        3789 -> {
            writeI32(f.param_1.plus(0xc), 1)
            3780
        }
        3790 -> {
            f.iVar24 = 1
            3789
        }
        3791 -> {
            f.fVar31 = f32(f32(((1.0) / (((f.dVar30) + (1.0))))))
            124
        }
        3792 -> {
            f.dVar30 = kotlin.math.exp(((f32((readF32(f.param_1.plus(0x254))) - (f.fVar80))) + (-(1.2))))
            3791
        }
        3793 -> {
            if ((b(((b((f.param_14) < (0x241))) != 0) || ((b((1.0) <= (f32((readF32(f.param_1.plus(0x254))) - (f.fVar80))))) != 0))) != 0) 3788 else 3792
        }
        3794 -> {
            f.iVar24 = 0
            3793
        }
        3795 -> {
            writeI32(f.param_1.plus(0xc), 1)
            3793
        }
        3796 -> {
            f.fVar34 = f32(((1.0) / (((f.fVar42) + (1.0)))))
            3795
        }
        3797 -> {
            f.iVar24 = 1
            3796
        }
        3798 -> {
            f.fVar42 = f32(kotlin.math.exp(((f.fVar25) + (-(2.0)))))
            3797
        }
        3799 -> {
            if ((b(((b(!((f.bVar12) != 0))) != 0) || ((b(((b(((b(((b((f.param_14) < (0x241))) != 0) || ((b(((b((0.7) <= (f.fVar70))) != 0) && ((b((0.7) <= (f.fVar31))) != 0))) != 0))) != 0) && ((b((1.5) <= (f.fVar25))) != 0))) != 0) || ((b(((b(((b((9.0) < (readF32(f.param_1.plus(0x250))))) != 0) && ((b((f.fVar42) < (14.0))) != 0))) != 0) && ((b(((f.bVar1).and(b((7.5) < (readF32(f.param_1.plus(0x1fc)))))) != 0)) != 0))) != 0))) != 0))) != 0) 3794 else 3798
        }
        3800 -> {
            f.fVar34 = f32(0.0)
            3799
        }
        3801 -> {
            if ((b(((b(uLt(((f.param_14) - (0xc)), 0x354))) != 0) && ((b((f.iVar24) == (0))) != 0))) != 0) 3800 else 3720
        }
        3802 -> {
            f.iVar24 = readI32(f.param_1.plus(0xc))
            3801
        }
        3803 -> {
            writeF32(f.param_1.plus(0x250), f32(f32(((f.dVar41) + (0.6)))))
            3802
        }
        3804 -> {
            if ((b(((b((-(1)) < (f.param_14))) != 0) && ((b((readF32(f.param_1.plus(0x250))) < (((f.dVar41) + (0.6))))) != 0))) != 0) 3803 else 3802
        }
        3805 -> {
            writeI32(f.pjVar4, 0)
            3804
        }
        3806 -> {
            f.iVar21 = 0
            3805
        }
        3807 -> {
            if ((b(((b(((b((f.iVar5) == (0))) != 0) && ((b((f32((f.fVar80) + (f32((f32((readF32(f.param_1.plus(0x254))) - (f.fVar79))) - (f.fVar79))))) < (0.0))) != 0))) != 0) && ((b((11.0) < (readF32(f.param_1.plus(0x250))))) != 0))) != 0) 3806 else 3804
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep119(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3808 -> {
            if ((b((f.iVar21) == (1))) != 0) 121 else 3804
        }
        3809 -> {
            122
        }
        3810 -> {
            if ((b((f.iVar21) == (2))) != 0) 3809 else 120
        }
        3811 -> {
            f.iVar21 = 2
            3804
        }
        3812 -> {
            123
        }
        3813 -> {
            if ((b(((b((1.5) < (f.fVar47))) != 0) && ((b((DAT_0012f030) < (f.dVar75))) != 0))) != 0) 3812 else 3804
        }
        3814 -> {
            f.iVar21 = 2
            3813
        }
        3815 -> {
            if ((b((readF32(f.param_1.plus(0x250))) <= (11.0))) != 0) 3811 else 3814
        }
        3816 -> {
            f.iVar21 = 2
            3804
        }
        3817 -> {
            if ((b((f.iVar5) == (0))) != 0) 3815 else 3816
        }
        3818 -> {
            writeF32(f.pjVar2, f32(readF32(f.pjVar3)))
            3804
        }
        3819 -> {
            f.iVar21 = 1
            3818
        }
        3820 -> {
            if ((b((f.iVar24) == (0))) != 0) 3819 else 3804
        }
        3821 -> {
            writeI32(f.pjVar4, 1)
            3820
        }
        3822 -> {
            f.iVar21 = 1
            3821
        }
        3823 -> {
            if ((b(((b((0.3) <= (f.fVar32))) != 0) || ((b((readF32(f.param_1.plus(0x250))) <= (11.0))) != 0))) != 0) 3817 else 123
        }
        3824 -> {
            120
        }
        3825 -> {
            writeI32(f.pjVar4, 1)
            3824
        }
        3826 -> {
            f.iVar21 = 1
            3825
        }
        3827 -> {
            if ((b(((b(((b((f.fVar32) < (f.fVar34))) != 0) && ((b((10.0) < (readF32(f.param_1.plus(0x250))))) != 0))) != 0) && ((b((f.iVar20) == (1))) != 0))) != 0) 3826 else 3823
        }
        3828 -> {
            121
        }
        3829 -> {
            f.iVar21 = 1
            3828
        }
        3830 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (DAT_0012ee70)))))
            3829
        }
        3831 -> {
            if ((b((readF32(f.pjVar3)) <= (readF32(f.pjVar2)))) != 0) 3830 else 3829
        }
        3832 -> {
            120
        }
        3833 -> {
            if ((b((f.iVar20) != (0))) != 0) 3832 else 3831
        }
        3834 -> {
            writeI32(f.pjVar4, 1)
            3833
        }
        3835 -> {
            f.iVar21 = 1
            3834
        }
        3836 -> {
            if ((b(((b(((b(((b((f.fVar32) < (0.3))) != 0) && ((b((11.0) < (readF32(f.param_1.plus(0x250))))) != 0))) != 0) && ((b((DAT_0012f098) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0) || ((b(((b(((b((f.iVar5) == (0))) != 0) && ((b((11.0) < (readF32(f.param_1.plus(0x250))))) != 0))) != 0) && ((b(((b((1.5) < (f.fVar47))) != 0) && ((b(((b((DAT_0012f030) < (f.dVar75))) != 0) && ((b((DAT_0012f048) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0))) != 0))) != 0))) != 0) 3835 else 3827
        }
        3837 -> {
            f.fVar32 = f32(f32((f.fVar80) + (f32((f32((readF32(f.param_1.plus(0x254))) - (f.fVar79))) - (f.fVar79)))))
            3836
        }
        3838 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (DAT_0012ee70)))))
            122
        }
        3839 -> {
            if ((b((f.iVar20) == (0))) != 0) 3838 else 122
        }
        else -> error("bad C state: $pc")
    }
}

