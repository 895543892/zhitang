@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v115gclip

internal fun ClippingfilterStep120(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3840 -> {
            writeF32(f.param_1.plus(0x274), f32(f.param_4))
            3839
        }
        3841 -> {
            if ((b(((b((f.param_4) < (readF32(f.param_1.plus(0x274))))) != 0) && ((b(((f.bVar8).and(b((0.0) < (readF32(f.param_1.plus(0x274)))))) != 0)) != 0))) != 0) 3840 else 3839
        }
        3842 -> {
            writeF32(f.param_1.plus(0x178), f32(f.param_4))
            3841
        }
        3843 -> {
            if ((b(((b((0.0) < (readF32(f.param_1.plus(0x178))))) != 0) && ((b(((f.bVar7).and(b((f.param_4) < (readF32(f.param_1.plus(0x178)))))) != 0)) != 0))) != 0) 3842 else 3841
        }
        3844 -> {
            f.fVar54 = f32(f.param_4)
            3843
        }
        3845 -> {
            writeF32(f.param_1.plus(0x218), f32(f.param_4))
            3844
        }
        3846 -> {
            if ((b((f.param_4) < (readF32(f.param_1.plus(0x218))))) != 0) 3845 else 3843
        }
        3847 -> {
            f.fVar54 = f32(readF32(f.param_1.plus(0x218)))
            3846
        }
        3848 -> {
            78
        }
        3849 -> {
            if ((b(((b(!((f.bVar12) != 0))) != 0) && ((b(!((f.bVar13) != 0))) != 0))) != 0) 3848 else 76
        }
        3850 -> {
            writeF32(f.param_1.plus(500), f32(f.param_4))
            3849
        }
        3851 -> {
            77
        }
        3852 -> {
            writeF32(f.param_1.plus(0x26c), f32(f.fVar22))
            3851
        }
        3853 -> {
            writeF32(f.param_1.plus(0x268), f32(f.fVar54))
            3852
        }
        3854 -> {
            if ((b((0xc) < (f.param_14))) != 0) 3853 else 75
        }
        3855 -> {
            f.fVar35 = f32(f.param_7)
            3824
        }
        3856 -> {
            f.fVar22 = f32(f.param_6)
            3855
        }
        3857 -> {
            writeI32(f.param_1.plus(0x220), f.uVar30)
            3856
        }
        3858 -> {
            f.fVar57 = f32(0.0)
            3857
        }
        3859 -> {
            writeI32(f.param_1.plus(0x218), 0x42480000)
            3858
        }
        3860 -> {
            f.fVar54 = f32(50.0)
            3859
        }
        3861 -> {
            f.uVar30 = readI32(f.param_1.plus(0x218))
            3860
        }
        3862 -> {
            writeF32(f.param_1.plus(0x21c), f32(readF32(f.param_1.plus(0x220))))
            3861
        }
        3863 -> {
            if ((b(((b(uLt(((f.param_14) - (0x480)), 0x6c0))) != 0) && ((b((readF32(f.param_1.plus(0x220))) < (readF32(f.param_1.plus(0x21c))))) != 0))) != 0) 3862 else 3861
        }
        3864 -> {
            writeF32(f.param_1.plus(0x260), f32(f.param_7))
            3863
        }
        3865 -> {
            writeI32(f.param_1.plus(0x140), f.uVar30)
            3864
        }
        3866 -> {
            writeI32(f.param_1.plus(0x15c), readI32(f.param_1.plus(0x140)))
            3865
        }
        3867 -> {
            writeF32(f.param_1.plus(0x13c), f32(((f.fVar35) / (f.fVar54))))
            3866
        }
        3868 -> {
            writeF32(f.param_1.plus(0x154), f32(((f.fVar57) / (f.fVar54))))
            3867
        }
        3869 -> {
            writeF32(f.param_1.plus(0x170), f32(((f.fVar22) / (f.fVar54))))
            3868
        }
        3870 -> {
            writeF32(f.param_1.plus(0x138), f32(f.param_7))
            3869
        }
        3871 -> {
            f.uVar30 = readI32(f.param_1.plus(0x138))
            3870
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep121(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3872 -> {
            if ((b(((f.lVar18).toInt()) != (0x5c))) != 0) 3879 else 3871
        }
        3873 -> {
            f.fVar35 = f32(((f.fVar35) + (readF32(f.param_1.plus((f.lVar5).toInt())))))
            3872
        }
        3874 -> {
            f.fVar57 = f32(((f.fVar57) + (readF32(f.param_1.plus((f.lVar4).toInt())))))
            3873
        }
        3875 -> {
            f.fVar22 = f32(((f.fVar22) + (readF32(f.param_1.plus((f.lVar3).toInt())))))
            3874
        }
        3876 -> {
            f.lVar18 = (((f.lVar18).toInt()) + (4))
            3875
        }
        3877 -> {
            f.lVar5 = (((f.lVar18).toInt()) + (0xd8))
            3876
        }
        3878 -> {
            f.lVar4 = (((f.lVar18).toInt()) + (0x7c))
            3877
        }
        3879 -> {
            f.lVar3 = (((f.lVar18).toInt()) + (0x20))
            3878
        }
        3880 -> {
            f.lVar18 = 0
            3879
        }
        3881 -> {
            writeI32(f.param_1.plus(0x158), f.uVar30)
            3880
        }
        3882 -> {
            writeF32(f.param_1.plus(0x25c), f32(f.param_6))
            3881
        }
        3883 -> {
            writeF32(f.param_1.plus(0x134), f32(f.param_6))
            3882
        }
        3884 -> {
            writeI32(f.param_1.plus(0x144), 0)
            3883
        }
        3885 -> {
            writeI32(f.param_1.plus(0x130), readI32(f.param_1.plus(0x260)))
            3884
        }
        3886 -> {
            writeI32(f.param_1.plus(0xd4), readI32(f.param_1.plus(0x25c)))
            3885
        }
        3887 -> {
            writeI32(f.param_1.plus(0x78), readI32(f.param_1.plus(600)))
            3886
        }
        3888 -> {
            f.fVar35 = f32(0.0)
            3887
        }
        3889 -> {
            writeF32(f.param_1.plus(0x150), f32(((((f.fVar35) + (readF32(f.param_1.plus(0x144))))) / (f.fVar54))))
            3888
        }
        3890 -> {
            f.fVar57 = f32(0.0)
            3889
        }
        3891 -> {
            f.fVar22 = f32(0.0)
            3890
        }
        3892 -> {
            writeF32(f.param_1.plus(0x14c), f32(((f.fVar35) + (readF32(f.param_1.plus(0x144))))))
            3891
        }
        3893 -> {
            f.uVar30 = readI32(f.param_1.plus(0x134))
            3892
        }
        3894 -> {
            writeI32(f.param_1.plus(0x160), readI32(f.param_1.plus(0x158)))
            3893
        }
        3895 -> {
            f.fVar35 = f32(readF32(f.param_1.plus(0x14c)))
            3894
        }
        3896 -> {
            f.fVar54 = f32(f32((((f.param_14) / (0x120))).toDouble()))
            3895
        }
        3897 -> {
            if ((b(((f.lVar18).toInt()) != (0))) != 0) 3902 else 3896
        }
        3898 -> {
            writeI32(f.pjVar1.plus(0xb4), readI32(f.pjVar1.plus(0xb8)))
            3897
        }
        3899 -> {
            writeI32(f.pjVar1.plus(0x58), readI32(f.pjVar1.plus(0x5c)))
            3898
        }
        3900 -> {
            writeI32(f.pjVar1.plus(-(4)), readI32(f.pjVar1))
            3899
        }
        3901 -> {
            f.lVar18 = (((f.lVar18).toInt()) + (4))
            3900
        }
        3902 -> {
            f.pjVar1 = f.param_1.plus((f.lVar18).toInt()).plus(0x7c)
            3901
        }
        3903 -> {
            f.lVar18 = -(0x58)
            3902
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep122(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3904 -> {
            76
        }
        3905 -> {
            if ((b(((f.bVar12) != 0) || ((f.bVar13) != 0))) != 0) 3904 else 78
        }
        3906 -> {
            writeF32(f.param_1.plus(500), f32(f.param_4))
            3905
        }
        3907 -> {
            writeF32(f.param_1.plus(0x1cc), f32(((((f.fVar54) + (readF32(f.param_1.plus(0x1cc))))) - (f.param_4))))
            3906
        }
        3908 -> {
            writeI32(f.param_1.plus(0x1d0), ((f.iVar20) + (1)))
            3907
        }
        3909 -> {
            75
        }
        3910 -> {
            writeI64(f.param_1.plus(0x1cc), (0).toLong())
            3909
        }
        3911 -> {
            writeF32(f.param_1.plus(0x1b0), f32(((readF32(f.param_1.plus(0x1b0))) + (readF32(f.param_1.plus(0x1cc))))))
            3910
        }
        3912 -> {
            writeF32(f.param_1.plus(0x1c0), f32(((readF32(f.param_1.plus(0x1c0))) + (f32((f.iVar20).toDouble())))))
            3911
        }
        3913 -> {
            writeI32(f.param_1.plus(0x1e0), f.iVar17)
            3912
        }
        3914 -> {
            f.iVar17 = ((f.iVar17) + (1))
            3913
        }
        3915 -> {
            if ((b((4) < (f.iVar20))) != 0) 3914 else 3910
        }
        3916 -> {
            if ((b((DAT_0012cdd0) < (((f.fVar54) - (f.param_4))))) != 0) 3915 else 3908
        }
        3917 -> {
            f.iVar20 = readI32(f.param_1.plus(0x1d0))
            3916
        }
        3918 -> {
            writeI64(f.param_1.plus(0x1c4), (0).toLong())
            3917
        }
        3919 -> {
            writeF32(f.param_1.plus(0x1bc), f32(((readF32(f.param_1.plus(0x1bc))) + (f32((f.iVar20).toDouble())))))
            3918
        }
        3920 -> {
            writeF32(f.param_1.plus(0x1ac), f32(((readF32(f.param_1.plus(0x1ac))) + (readF32(f.param_1.plus(0x1c4))))))
            3919
        }
        3921 -> {
            writeI32(f.param_1.plus(0x1dc), f.iVar16)
            3920
        }
        3922 -> {
            f.iVar16 = ((f.iVar16) + (1))
            3921
        }
        3923 -> {
            if ((b((4) < (f.iVar20))) != 0) 3922 else 3918
        }
        3924 -> {
            writeF32(f.param_1.plus(0x1c4), f32(((((f.fVar54) + (readF32(f.param_1.plus(0x1c4))))) - (f.param_4))))
            3917
        }
        3925 -> {
            writeI32(f.param_1.plus(0x1c8), ((f.iVar20) + (1)))
            3924
        }
        3926 -> {
            if ((b((((f.fVar54) - (f.param_4))) <= (DAT_0012cdc8))) != 0) 3923 else 3925
        }
        3927 -> {
            f.iVar20 = readI32(f.param_1.plus(0x1c8))
            3926
        }
        3928 -> {
            f.fVar54 = f32(readF32(f.param_1.plus(500)))
            3927
        }
        3929 -> {
            75
        }
        3930 -> {
            if ((b((f.param_14) < (0xd))) != 0) 3929 else 77
        }
        3931 -> {
            writeF32(f.param_1.plus(0x26c), f32(((readF32(f.param_1.plus(0x1f0))) / (f.fVar54))))
            3930
        }
        3932 -> {
            writeF32(f.param_1.plus(0x268), f32(((readF32(f.param_1.plus(0x1e8))) / (f.fVar54))))
            3931
        }
        3933 -> {
            f.fVar54 = f32(f32((readI32(f.param_1.plus(0x264))).toDouble()))
            3932
        }
        3934 -> {
            if ((b((readI32(f.param_1.plus(0x264))) < (1))) != 0) 3854 else 3933
        }
        3935 -> {
            f.fVar22 = f32(f.param_4)
            3934
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep123(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3936 -> {
            writeF32(f.param_1.plus(0x1ec), f32(f.param_4))
            3935
        }
        3937 -> {
            if ((b((f.fVar22) < (f.param_4))) != 0) 3936 else 3934
        }
        3938 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x1ec)))
            3937
        }
        3939 -> {
            f.fVar54 = f32(f.param_4)
            3938
        }
        3940 -> {
            writeF32(f.param_1.plus(0x1e4), f32(f.param_4))
            3939
        }
        3941 -> {
            if ((b((f.param_4) < (readF32(f.param_1.plus(0x1e4))))) != 0) 3940 else 3938
        }
        3942 -> {
            f.fVar54 = f32(readF32(f.param_1.plus(0x1e4)))
            3941
        }
        3943 -> {
            f.fVar22 = f32(0.0)
            3934
        }
        3944 -> {
            writeI32(f.param_1.plus(0x1e4), 0x42c80000)
            3943
        }
        3945 -> {
            writeF32(f.param_1.plus(0x1f0), f32(((readF32(f.param_1.plus(0x1f0))) + (f.fVar22))))
            3944
        }
        3946 -> {
            writeI32(f.param_1.plus(0x1ec), 0)
            3945
        }
        3947 -> {
            f.fVar54 = f32(100.0)
            3946
        }
        3948 -> {
            writeF32(f.param_1.plus(0x1e8), f32(f.fVar54))
            3947
        }
        3949 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x1ec)))
            3948
        }
        3950 -> {
            f.fVar54 = f32(((readF32(f.param_1.plus(0x1e8))) + (readF32(f.param_1.plus(0x1e4)))))
            3949
        }
        3951 -> {
            f.fVar54 = f32(((readF32(f.param_1.plus(0x1e8))) + (((((readF32(f.param_1.plus(0x1e4))) + (f.fVar54))) * (0.5)))))
            3949
        }
        3952 -> {
            if ((b(((b((0x240) < (f.param_14))) != 0) || ((b((2.5) <= (readF32(f.param_1.plus(0x178))))) != 0))) != 0) 3950 else 3951
        }
        3953 -> {
            writeF32(f.param_1.plus(0x1b8), f32(((readF32(f.param_1.plus(0x1c0))) / (f32((f.iVar17).toDouble())))))
            3952
        }
        3954 -> {
            if ((b((0) < (f.iVar17))) != 0) 3953 else 3952
        }
        3955 -> {
            writeF32(f.param_1.plus(0x1b4), f32(((readF32(f.param_1.plus(0x1bc))) / (f32((f.iVar16).toDouble())))))
            3954
        }
        3956 -> {
            if ((b((0) < (f.iVar16))) != 0) 3955 else 3954
        }
        3957 -> {
            writeI32(f.param_1.plus(0x264), ((readI32(f.param_1.plus(0x264))) + (1)))
            3956
        }
        3958 -> {
            if ((b(((f.bVar12) != 0) || ((f.bVar13) != 0))) != 0) 3942 else 3957
        }
        3959 -> {
            f.bVar12 = b((b((f.param_14) < (1))) != 0)
            3958
        }
        3960 -> {
            f.bVar13 = b((b((((f.param_14) % (0x120))) != (0))) != 0)
            3959
        }
        3961 -> {
            writeF32(f.param_1.plus(0x24c), f32(((readF32(f.param_1.plus(0x1b0))) / (readF32(f.param_1.plus(0x1c0))))))
            3960
        }
        3962 -> {
            writeF32(f.param_1.plus(0x1d8), f32(((readF32(f.param_1.plus(0x1c0))) / (f32((f.iVar17).toDouble())))))
            3961
        }
        3963 -> {
            if ((b((0) < (f.iVar17))) != 0) 3962 else 3960
        }
        3964 -> {
            f.iVar17 = readI32(f.param_1.plus(0x1e0))
            3963
        }
        3965 -> {
            writeF32(f.param_1.plus(0x248), f32(((readF32(f.param_1.plus(0x1ac))) / (readF32(f.param_1.plus(0x1bc))))))
            3964
        }
        3966 -> {
            writeF32(f.param_1.plus(0x1d4), f32(((readF32(f.param_1.plus(0x1bc))) / (f32((f.iVar16).toDouble())))))
            3965
        }
        3967 -> {
            if ((b((0) < (f.iVar16))) != 0) 3966 else 3964
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep124(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3968 -> {
            f.iVar16 = readI32(f.param_1.plus(0x1dc))
            3967
        }
        3969 -> {
            73
        }
        3970 -> {
            if ((b(((b(((b((f.iVar15) == (1))) != 0) && ((b((f.fVar55) < (7.5))) != 0))) != 0) && ((b(((b((12.0) < (readF32(f.param_1.plus(0x230))))) != 0) && ((b((0.6) < (((f.fVar55) + (((((readF32(f.param_1.plus(0x230))) - (f.fVar54))) - (f.fVar54))))))) != 0))) != 0))) != 0) 3969 else 74
        }
        3971 -> {
            73
        }
        3972 -> {
            if ((b(((b(((b((f.dVar39) <= (4.8))) != 0) || ((b((7.8) <= (readF32(f.param_1.plus(0x230))))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x18c))) <= (72.0))) != 0) && ((b(((b((f.dVar39) <= (DAT_0012cf90))) != 0) || ((b((readF32(f.param_1.plus(0x18c))) <= (60.0))) != 0))) != 0))) != 0))) != 0) 3971 else 74
        }
        3973 -> {
            72
        }
        3974 -> {
            if ((b((DAT_0012cf88) <= (f.fVar35))) != 0) 3973 else 3972
        }
        3975 -> {
            if ((b(((b((f.iVar15) == (1))) != 0) || ((b((f.fVar40) < (f.fVar22))) != 0))) != 0) 3974 else 74
        }
        3976 -> {
            if ((b((f.dVar42) <= (DAT_0012cf80))) != 0) 72 else 3975
        }
        3977 -> {
            writeF32(f.param_1.plus(0x208), f32(f.fVar40))
            74
        }
        3978 -> {
            writeI32(f.param_1.plus(0x174), 0)
            3977
        }
        3979 -> {
            f.iVar15 = 0
            3978
        }
        3980 -> {
            74
        }
        3981 -> {
            f.iVar15 = 1
            3980
        }
        3982 -> {
            if ((b(((b(((b((5.3) < (f.dVar39))) != 0) && ((b(((b((readF32(f.param_1.plus(0x230))) < (8.2))) != 0) && ((b((readF32(f.param_1.plus(0x18c))) < (60.0))) != 0))) != 0))) != 0) || ((b(((b(((b((6.0) < (f.fVar55))) != 0) && ((b((readF32(f.param_1.plus(0x230))) < (8.6))) != 0))) != 0) || ((b(((b(((b(((b((6.5) < (f.fVar55))) != 0) && ((b((readF32(f.param_1.plus(0x230))) < (11.0))) != 0))) != 0) && ((b((1.2) < (((readF32(f.param_1.plus(0x13c))) - (readF32(f.param_1.plus(0x170))))))) != 0))) != 0) || ((b(((b(((b((5.3) < (f.dVar39))) != 0) && ((b((readF32(f.param_1.plus(0x230))) < (8.0))) != 0))) != 0) && ((b((((readF32(f.param_1.plus(0x13c))) - (readF32(f.param_1.plus(0x170))))) < (DAT_0012ccb8))) != 0))) != 0))) != 0))) != 0))) != 0) 3981 else 73
        }
        3983 -> {
            if ((b(((b(((b(((b((f.fVar22) < (f.fVar40))) != 0) || ((b((DAT_0012cf78) <= (kotlin.math.abs(f.fVar57)))) != 0))) != 0) || ((b((f.dVar42) <= (DAT_0012cdd8))) != 0))) != 0) || ((b((f.iVar15) != (1))) != 0))) != 0) 3976 else 3982
        }
        3984 -> {
            f.dVar42 = ((f.fVar35) - (kotlin.math.abs(f.fVar57)))
            3983
        }
        3985 -> {
            f.fVar22 = f32(f.fVar40)
            3984
        }
        3986 -> {
            writeI32(f.param_1.plus(0x174), 0)
            3985
        }
        3987 -> {
            writeF32(f.param_1.plus(0x208), f32(f.fVar40))
            3986
        }
        3988 -> {
            f.iVar15 = 0
            3987
        }
        3989 -> {
            if ((b(((b(((b(((b((f.fVar35) < (0.3))) != 0) && ((b((((f.fVar35) + (f.fVar57))) < (DAT_0012cf60))) != 0))) != 0) || ((b((((f.fVar35) + (f.fVar57))) < (DAT_0012cf68))) != 0))) != 0) && ((b((DAT_0012cf70) < (f.fVar57))) != 0))) != 0) 3988 else 3984
        }
        3990 -> {
            f.iVar15 = 1
            3989
        }
        3991 -> {
            f.fVar57 = f32(readF32(f.param_1.plus(0x24c)))
            3990
        }
        3992 -> {
            f.fVar35 = f32(readF32(f.param_1.plus(0x248)))
            3991
        }
        3993 -> {
            writeI32(f.param_1.plus(0x174), 1)
            70
        }
        3994 -> {
            writeF32(f.param_1.plus(0x208), f32(f.fVar22))
            3993
        }
        3995 -> {
            f.fVar22 = f32(f32(f.dVar31))
            69
        }
        3996 -> {
            f.dVar31 = ((f.dVar31) + (f.dVar62))
            3995
        }
        3997 -> {
            f.dVar31 = ((((f.dVar31) + (f.dVar42))) / (f.dVar31))
            61
        }
        3998 -> {
            58
        }
        3999 -> {
            if ((b(((b(((b((f.dVar31) <= (DAT_0012ce60))) != 0) || ((b(((b((5.3) <= (f.dVar31))) != 0) || ((b((f.dVar48) <= (DAT_0012cdc0))) != 0))) != 0))) != 0) || ((run { run { f.dVar42 = DAT_0012ce58; DAT_0012ce58 }; b((((f.fVar55) - (f.fVar78))) <= (1.0)) }) != 0))) != 0) 3998 else 60
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep125(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4000 -> {
            71
        }
        4001 -> {
            f.iVar15 = 0
            4000
        }
        4002 -> {
            47
        }
        4003 -> {
            f.dVar42 = -(5.3)
            4002
        }
        4004 -> {
            47
        }
        4005 -> {
            f.dVar42 = -(5.6)
            4004
        }
        4006 -> {
            if ((b((5.6) < (f.dVar39))) != 0) 4005 else 55
        }
        4007 -> {
            46
        }
        4008 -> {
            if ((b((readF32(f.param_1.plus(8))) <= (60.0))) != 0) 4007 else 4006
        }
        4009 -> {
            if ((b(((b(((b(((b(((b((-(0.3)) <= (f.dVar42))) != 0) || ((b((0.3) <= (readF32(f.param_1.plus(0x248))))) != 0))) != 0) || ((b((DAT_0012cc78) <= (((f.fVar23) + (readF32(f.param_1.plus(0x248))))))) != 0))) != 0) && ((b((3.9) <= (readF32(f.param_1.plus(0x274))))) != 0))) != 0) && ((b(((b(((b((f.fVar57) <= (10.5))) != 0) || ((b((f.fVar35) <= (60.0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1d4))) <= (6.5))) != 0))) != 0))) != 0) 4008 else 58
        }
        4010 -> {
            56
        }
        4011 -> {
            69
        }
        4012 -> {
            f.fVar22 = f32(((f.fVar40) + (((((f.fVar55) + (-(6.0)))) / (f.fVar55)))))
            4011
        }
        4013 -> {
            if ((b(((b((8.5) <= (f.fVar71))) != 0) || ((b((6.5) <= (f.fVar55))) != 0))) != 0) 4012 else 4010
        }
        4014 -> {
            if ((b((6.0) < (f.fVar55))) != 0) 4013 else 4009
        }
        4015 -> {
            if ((b(((b(((b((f.fVar35) <= (60.0))) != 0) || ((b((f.fVar57) <= (11.0))) != 0))) != 0) || ((b(((b((f.fVar36) <= (6.5))) != 0) && ((b((readF32(f.param_1.plus(0x1d4))) <= (6.5))) != 0))) != 0))) != 0) 4014 else 58
        }
        4016 -> {
            64
        }
        4017 -> {
            f.dVar31 = ((((f.dVar39) + (f.dVar42))) / (f.dVar39))
            4016
        }
        4018 -> {
            f.dVar42 = -(7.3)
            4017
        }
        4019 -> {
            58
        }
        4020 -> {
            61
        }
        4021 -> {
            f.dVar31 = ((((f.dVar42) + (f.dVar39))) / (f.dVar39))
            4020
        }
        4022 -> {
            58
        }
        4023 -> {
            writeF32(f.param_1.plus(0x208), f32(f.fVar22))
            4022
        }
        4024 -> {
            f.fVar22 = f32(f32(((((((f.dVar39) + (-(5.5)))) / (f.dVar39))) + (f.dVar62))))
            4023
        }
        4025 -> {
            if ((b((5.5) < (f.fVar55))) != 0) 4024 else 54
        }
        4026 -> {
            f.dVar42 = DAT_0012cf20
            4025
        }
        4027 -> {
            f.dVar42 = -(5.5)
            54
        }
        4028 -> {
            if ((b(((b((f.fVar55) <= (5.5))) != 0) || ((b(((b((f.dVar48) <= (DAT_0012ce68))) != 0) && ((b((readF32(f.param_1.plus(0x18c))) <= (48.0))) != 0))) != 0))) != 0) 4026 else 4027
        }
        4029 -> {
            if ((b(((b(((b(((b(((b((DAT_0012cc80) < (f.dVar32))) != 0) && ((b((DAT_0012cf18) < (f.dVar39))) != 0))) != 0) && ((b((f.fVar55) < (6.0))) != 0))) != 0) && ((b(((b((7.0) < (readF32(f.param_1.plus(0x1d4))))) != 0) && ((b((f.fVar71) < (8.0))) != 0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x22c))) < (10.0))) != 0))) != 0) 4028 else 4019
        }
        4030 -> {
            50
        }
        4031 -> {
            f.dVar42 = -(6.3)
            4030
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep126(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4032 -> {
            if ((b(((b(((b((1.0) < (f.fVar60))) != 0) || ((b((8.5) < (f.fVar36))) != 0))) != 0) && ((b(((b((f.fVar71) < (11.0))) != 0) && ((b((6.5) < (f.fVar55))) != 0))) != 0))) != 0) 4031 else 4029
        }
        4033 -> {
            if ((b(((b(((b(((b((f.fVar60) <= (1.0))) != 0) && ((b((f.fVar36) <= (8.5))) != 0))) != 0) || ((b((11.5) <= (f.fVar71))) != 0))) != 0) || ((b((f.fVar55) <= (7.5))) != 0))) != 0) 4032 else 4018
        }
        4034 -> {
            f.dVar42 = -(6.3)
            4017
        }
        4035 -> {
            53
        }
        4036 -> {
            50
        }
        4037 -> {
            57
        }
        4038 -> {
            if ((b((DAT_0012cf28) <= (f.dVar39))) != 0) 4037 else 4036
        }
        4039 -> {
            f.dVar42 = -(5.5)
            4036
        }
        4040 -> {
            if ((b((f.fVar55) < (6.5))) != 0) 4039 else 4036
        }
        4041 -> {
            if ((b((9.0) <= (f.fVar71))) != 0) 4038 else 4040
        }
        4042 -> {
            f.dVar42 = DAT_0012cf30
            4041
        }
        4043 -> {
            if ((b(((b(((b(((b((DAT_0012ccb8) < (f.dVar32))) != 0) || ((b((8.5) < (f.fVar36))) != 0))) != 0) && ((b((6.0) < (f.fVar55))) != 0))) != 0) && ((b(((b((DAT_0012cde0) < (readF32(f.param_1.plus(0x274))))) != 0) && ((b((readF32(f.param_1.plus(0x22c))) < (13.0))) != 0))) != 0))) != 0) 4042 else 4035
        }
        4044 -> {
            if ((b(((b(((b((f.dVar32) <= (DAT_0012ccb8))) != 0) || ((b((f.fVar55) <= (6.5))) != 0))) != 0) || ((b((60.0) <= (readF32(f.param_1.plus(0x18c))))) != 0))) != 0) 4043 else 4034
        }
        4045 -> {
            if ((b((10.0) <= (f.fVar71))) != 0) 53 else 4044
        }
        4046 -> {
            54
        }
        4047 -> {
            f.dVar42 = -(5.8)
            4046
        }
        4048 -> {
            if ((b((8.5) <= (f.fVar71))) != 0) 4047 else 4046
        }
        4049 -> {
            f.dVar42 = -(5.5)
            4048
        }
        4050 -> {
            if ((b(((b(((b((1.0) < (f.fVar60))) != 0) && ((b((f.fVar71) < (9.0))) != 0))) != 0) && ((b(((b((6.0) < (f.fVar55))) != 0) && ((b(((b((readF32(f.param_1.plus(0x18c))) < (60.0))) != 0) && ((b((readF32(f.param_1.plus(0x22c))) < (13.0))) != 0))) != 0))) != 0))) != 0) 4049 else 4045
        }
        4051 -> {
            58
        }
        4052 -> {
            52
        }
        4053 -> {
            if ((b((f.fVar55) <= (6.0))) != 0) 4052 else 4051
        }
        4054 -> {
            55
        }
        4055 -> {
            47
        }
        4056 -> {
            f.dVar42 = -(5.5)
            4055
        }
        4057 -> {
            if ((b((readF32(f.param_1.plus(0x248))) < (0.3))) != 0) 4056 else 4054
        }
        4058 -> {
            46
        }
        4059 -> {
            if ((b(((b(((b(((b((2.0) < (f.fVar60))) != 0) && ((b((f.dVar31) < (DAT_0012cf38))) != 0))) != 0) && ((b((8.0) < (f.fVar36))) != 0))) != 0) && ((b((8.0) < (readF32(f.param_1.plus(0x1d4))))) != 0))) != 0) 4058 else 4057
        }
        4060 -> {
            63
        }
        4061 -> {
            f.fVar78 = f32(((((f.fVar55) + (-(5.0)))) / (f.fVar55)))
            4060
        }
        4062 -> {
            if ((b((f.fVar55) <= (5.5))) != 0) 4061 else 4059
        }
        4063 -> {
            if ((b(((b(((b((2.0) <= (f.fVar60))) != 0) || ((b(((b((f.dVar33) <= (8.2))) != 0) || ((b((readF32(f.param_1.plus(0x1d4))) <= (8.2))) != 0))) != 0))) != 0) && ((b(((b((DAT_0012ce68) <= (f.dVar33))) != 0) || ((b(((b((3.5) <= (readF32(f.param_1.plus(0x274))))) != 0) || ((b((readF32(f.param_1.plus(0x18c))) <= (39.0))) != 0))) != 0))) != 0))) != 0) 4062 else 4051
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep127(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4064 -> {
            if ((b(((b((f.fVar55) <= (6.0))) != 0) && ((b(((b((f.dVar42) <= (-(0.35)))) != 0) || ((b((readF32(f.param_1.plus(0x21c))) <= (readF32(f.param_1.plus(0x218))))) != 0))) != 0))) != 0) 52 else 4051
        }
        4065 -> {
            if ((b((((f.param_14) - (readI32(f.param_1.plus(0x228))))) < (0x241))) != 0) 4053 else 4064
        }
        4066 -> {
            if ((b((f.fVar55) <= (7.0))) != 0) 4065 else 4051
        }
        4067 -> {
            if ((b(((b(((b(((b((DAT_0012cca8) < (f.dVar32))) != 0) && ((b(((b((f.dVar42) < (DAT_0012cf10))) != 0) || ((b((kotlin.math.abs(f.fVar23)) < (readF32(f.param_1.plus(0x248))))) != 0))) != 0))) != 0) && ((b((5.1) < (f.dVar39))) != 0))) != 0) && ((b((2.9) < (readF32(f.param_1.plus(0x274))))) != 0))) != 0) 4066 else 4050
        }
        4068 -> {
            68
        }
        4069 -> {
            f.fVar36 = f32(((((f.fVar55) + (-(5.0)))) / (f.fVar55)))
            4068
        }
        4070 -> {
            66
        }
        4071 -> {
            f.dVar42 = ((((f.dVar39) + (DAT_0012cf20))) / (f.dVar39))
            4070
        }
        4072 -> {
            if ((b(((b((f.dVar31) <= (3.3))) != 0) || ((b((54.0) <= (readF32(f.param_1.plus(0x18c))))) != 0))) != 0) 4071 else 4069
        }
        4073 -> {
            if ((b(((b(((b((f.dVar48) < (DAT_0012cf08))) != 0) && ((b((DAT_0012cc80) < (f.dVar32))) != 0))) != 0) && ((b(((b((5.1) < (f.dVar39))) != 0) && ((b((readF32(f.param_1.plus(0x22c))) < (10.0))) != 0))) != 0))) != 0) 4072 else 4067
        }
        4074 -> {
            if ((b(((b(((b((DAT_0012ce68) <= (f.dVar48))) != 0) || ((b((f.dVar39) <= (5.3))) != 0))) != 0) || ((b(((b((8.5) <= (f.fVar36))) != 0) || ((b(((run { run { f.fVar35 = f32(readF32(f.param_1.plus(0x18c))); f32(readF32(f.param_1.plus(0x18c))) }; b(((b((f.fVar35) <= (48.0))) != 0) || ((b((DAT_0012cca8) <= (((((f.fVar71) - (f.fVar54))) / (f.fVar25))))) != 0)) }) != 0) || ((run { run { f.fVar57 = f32(readF32(f.param_1.plus(0x22c))); f32(readF32(f.param_1.plus(0x22c))) }; b((14.0) <= (f.fVar57)) }) != 0))) != 0))) != 0))) != 0) 4073 else 4015
        }
        4075 -> {
            54
        }
        4076 -> {
            f.dVar42 = -(5.0)
            4075
        }
        4077 -> {
            if ((b((DAT_0012cd18) <= (f.fVar35))) != 0) 4076 else 4075
        }
        4078 -> {
            f.dVar42 = DAT_0012cf40
            4077
        }
        4079 -> {
            58
        }
        4080 -> {
            if ((b(((b((f.dVar32) < (DAT_0012ccb8))) != 0) || ((run { run { f.fVar35 = f32(readF32(f.param_1.plus(0x1d4))); f32(readF32(f.param_1.plus(0x1d4))) }; b((f.fVar35) < (7.0)) }) != 0))) != 0) 4079 else 4078
        }
        4081 -> {
            f.fVar35 = f32(readF32(f.param_1.plus(0x1d4)))
            4078
        }
        4082 -> {
            if ((b((f.dVar31) < (DAT_0012ce60))) != 0) 4080 else 4081
        }
        4083 -> {
            47
        }
        4084 -> {
            if ((b(((b((f.fVar71) < (6.5))) != 0) && ((run { run { f.dVar42 = DAT_0012ce58; DAT_0012ce58 }; b((72.0) < (readF32(f.param_1.plus(0x18c)))) }) != 0))) != 0) 4083 else 4082
        }
        4085 -> {
            69
        }
        4086 -> {
            f.fVar22 = f32(((f.fVar40) + (((((f.fVar55) + (-(5.0)))) / (f.fVar55)))))
            4085
        }
        4087 -> {
            67
        }
        4088 -> {
            f.dVar31 = ((((f.dVar39) + (-(5.5)))) / (f.dVar39))
            4087
        }
        4089 -> {
            if ((b(((b(((b((8.0) <= (f.fVar71))) != 0) && ((b((DAT_0012cf48) <= (f.dVar42))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x248))) <= (DAT_0012cf50))) != 0))) != 0) 4088 else 4086
        }
        4090 -> {
            if ((b((5.5) < (f.fVar55))) != 0) 4089 else 4084
        }
        4091 -> {
            if ((b(((b(((b((f.dVar32) <= (0.85))) != 0) || ((b((readF32(f.param_1.plus(0x22c))) <= (10.0))) != 0))) != 0) || ((b((3.5) <= (readF32(f.param_1.plus(0x178))))) != 0))) != 0) 4090 else 58
        }
        4092 -> {
            69
        }
        4093 -> {
            f.fVar22 = f32(f32(((((((f.dVar39) + (-(5.8)))) / (f.dVar39))) + (f.dVar62))))
            4092
        }
        4094 -> {
            if ((b((6.0) < (f.fVar55))) != 0) 56 else 4091
        }
        4095 -> {
            if ((b(((b(((b(((b(((b(((b((7.8) <= (f.dVar48))) != 0) || ((b((f.dVar39) <= (5.1))) != 0))) != 0) || ((b((8.0) <= (f.fVar36))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x18c))) <= (48.0))) != 0))) != 0) || ((b(((b((DAT_0012cc40) <= (f.fVar25))) != 0) && ((b((DAT_0012cca8) <= (((((f.fVar71) - (f.fVar54))) / (f.fVar25))))) != 0))) != 0))) != 0) || ((b((11.0) <= (readF32(f.param_1.plus(0x22c))))) != 0))) != 0) 4074 else 4094
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep128(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4096 -> {
            f.dVar48 = f.fVar71
            4095
        }
        4097 -> {
            54
        }
        4098 -> {
            f.dVar42 = -(5.3)
            4097
        }
        4099 -> {
            if ((b(((b(((b(((b((5.0) < (f.fVar55))) != 0) && ((b((f.fVar26) < (2.3))) != 0))) != 0) && ((b((5.5) < (f.fVar55))) != 0))) != 0) && ((b((3.5) < (readF32(f.param_1.plus(0x274))))) != 0))) != 0) 4098 else 58
        }
        4100 -> {
            49
        }
        4101 -> {
            f.fVar22 = f32(((f.fVar55) + (-(6.0))))
            4100
        }
        4102 -> {
            50
        }
        4103 -> {
            f.dVar42 = -(5.6)
            4102
        }
        4104 -> {
            if ((b((f.dVar39) <= (6.3))) != 0) 4103 else 57
        }
        4105 -> {
            if ((b((6.0) < (f.fVar55))) != 0) 4104 else 4099
        }
        4106 -> {
            51
        }
        4107 -> {
            f.dVar42 = -(6.5)
            4106
        }
        4108 -> {
            if ((b((7.0) < (f.fVar55))) != 0) 4107 else 4105
        }
        4109 -> {
            if ((b(((b((10.0) <= (f.fVar71))) != 0) || ((b((DAT_0012cf00) <= (f.dVar42))) != 0))) != 0) 4096 else 4108
        }
        4110 -> {
            if ((b(((b((f.param_12) <= (13.5))) != 0) || ((b(((b((0.6) <= (f.fVar57))) != 0) && ((b((0.6) <= (f.fVar35))) != 0))) != 0))) != 0) 4109 else 58
        }
        4111 -> {
            60
        }
        4112 -> {
            if ((b(((b((f.fVar78) < (4.5))) != 0) && ((run { run { f.dVar42 = DAT_0012cf58; DAT_0012cf58 }; b((3.9) < (f.dVar31)) }) != 0))) != 0) 4111 else 58
        }
        4113 -> {
            if ((b(((b(((b((DAT_0012ce98) <= (f.dVar42))) != 0) || ((b((kotlin.math.abs(f.fVar23)) <= (readF32(f.param_1.plus(0x248))))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x248))) <= (DAT_0012ccb0))) != 0))) != 0) 4110 else 4112
        }
        4114 -> {
            f.dVar42 = f.fVar23
            4113
        }
        4115 -> {
            f.fVar23 = f32(readF32(f.param_1.plus(0x24c)))
            4114
        }
        4116 -> {
            if ((b(((b((f.fVar24) <= (5.5))) != 0) || ((b(((b(((b((10.5) <= (readF32(f.param_1.plus(0x150))))) != 0) || ((b((5.5) <= (((readF32(f.param_1.plus(0x150))) - (f.fVar78))))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x18c))) <= (66.0))) != 0))) != 0))) != 0) 4115 else 59
        }
        4117 -> {
            62
        }
        4118 -> {
            f.dVar31 = ((((f.dVar39) + (f.dVar42))) / (f.dVar39))
            4117
        }
        4119 -> {
            if ((b(((b(((b((5.0) < (f.fVar55))) != 0) && ((b((f.fVar26) < (1.5))) != 0))) != 0) && ((b(((b((3.9) < (readF32(f.param_1.plus(0x274))))) != 0) && ((b(((b((f.fVar71) < (7.0))) != 0) && ((run { run { f.dVar42 = DAT_0012ce58; DAT_0012ce58 }; b((60.0) < (readF32(f.param_1.plus(0x18c)))) }) != 0))) != 0))) != 0))) != 0) 51 else 4116
        }
        4120 -> {
            58
        }
        4121 -> {
            60
        }
        4122 -> {
            f.dVar42 = -(4.5)
            4121
        }
        4123 -> {
            if ((b(((b(((b((4.8) <= (f.dVar31))) != 0) || ((b((readF32(f.param_1.plus(8))) <= (54.0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x22c))) <= (10.0))) != 0))) != 0) 4122 else 4120
        }
        4124 -> {
            if ((b(((b(((b(((b(((b(((b((kotlin.math.abs(f.fVar23)) < (1.0))) != 0) && ((b((f.fVar26) < (2.0))) != 0))) != 0) && ((b((72.0) < (readF32(f.param_1.plus(0x18c))))) != 0))) != 0) && ((b(((b((((readF32(f.param_1.plus(0x150))) - (f.fVar24))) < (8.0))) != 0) && ((b((4.5) < (f.fVar78))) != 0))) != 0))) != 0) && ((b(((b((f.fVar26) < (DAT_0012cef8))) != 0) && ((b(((b((5.3) < (f.dVar39))) != 0) && ((b((readF32(f.param_1.plus(8))) < (60.0))) != 0))) != 0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x22c))) < (13.0))) != 0))) != 0) 4123 else 4119
        }
        4125 -> {
            54
        }
        4126 -> {
            58
        }
        4127 -> {
            60
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep129(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4128 -> {
            f.dVar42 = -(4.3)
            4127
        }
        4129 -> {
            59
        }
        4130 -> {
            if ((b((60.0) <= (readF32(f.param_1.plus(8))))) != 0) 4129 else 4128
        }
        4131 -> {
            if ((b(((b((4.3) <= (f.dVar31))) != 0) && ((b((((readF32(f.param_1.plus(0x150))) - (f.fVar24))) <= (9.0))) != 0))) != 0) 4130 else 4126
        }
        4132 -> {
            if ((b(((b((DAT_0012cca8) <= (f.fVar26))) != 0) || ((run { run { f.dVar42 = DAT_0012ce58; DAT_0012ce58 }; b((f.dVar39) <= (DAT_0012cf18)) }) != 0))) != 0) 4131 else 4125
        }
        4133 -> {
            45
        }
        4134 -> {
            f.dVar31 = ((((((f.dVar42) + (f.dVar31))) / (f.dVar31))) + (f.dVar62))
            4133
        }
        4135 -> {
            f.dVar42 = -(3.5)
            4134
        }
        4136 -> {
            if ((b((f.fVar60) <= (1.0))) != 0) 4135 else 4134
        }
        4137 -> {
            f.dVar42 = -(3.3)
            4136
        }
        4138 -> {
            if ((b(((b((3.5) < (f.fVar78))) != 0) && ((b(((b((f.dVar31) < (4.3))) != 0) && ((b((DAT_0012cf18) < (f.dVar39))) != 0))) != 0))) != 0) 4137 else 4132
        }
        4139 -> {
            if ((b(((b(((b(((b(((b(((b((f.dVar48) < (0.6))) != 0) && ((b((kotlin.math.abs(f.fVar23)) < (0.7))) != 0))) != 0) && ((b((66.0) < (readF32(f.param_1.plus(0x18c))))) != 0))) != 0) && ((b(((b((f.fVar26) < (3.0))) != 0) && ((b(((b((f.dVar33) < (7.8))) != 0) || ((b((readF32(f.param_1.plus(0x1d4))) < (7.8))) != 0))) != 0))) != 0))) != 0) && ((b((6.5) < (f.fVar71))) != 0))) != 0) && ((b(((b((7.8) < (readF32(f.param_1.plus(0x150))))) != 0) && ((b((readF32(f.param_1.plus(0x22c))) < (11.0))) != 0))) != 0))) != 0) 4138 else 4124
        }
        4140 -> {
            f.dVar48 = ((f.fVar24) - (f.fVar78))
            4139
        }
        4141 -> {
            65
        }
        4142 -> {
            f.dVar32 = ((((f.dVar39) + (f.dVar42))) / (f.dVar39))
            4141
        }
        4143 -> {
            f.dVar42 = -(5.3)
            50
        }
        4144 -> {
            69
        }
        4145 -> {
            f.fVar22 = f32(((f.fVar40) + (((f.fVar22) / (f.fVar55)))))
            4144
        }
        4146 -> {
            f.fVar22 = f32(((f.fVar55) + (-(5.0))))
            49
        }
        4147 -> {
            if ((b(((b((f.fVar36) <= (6.0))) != 0) || ((b((f.fVar55) <= (5.5))) != 0))) != 0) 48 else 4143
        }
        4148 -> {
            58
        }
        4149 -> {
            69
        }
        4150 -> {
            f.fVar22 = f32(f32(((((((f.dVar39) + (f.dVar42))) / (f.dVar39))) + (f.dVar62))))
            4149
        }
        4151 -> {
            f.dVar42 = -(5.3)
            47
        }
        4152 -> {
            69
        }
        4153 -> {
            f.fVar22 = f32(((f.fVar40) + (((((f.fVar55) + (-(5.0)))) / (f.fVar55)))))
            4152
        }
        4154 -> {
            if ((b((f.fVar55) < (5.5))) != 0) 46 else 4151
        }
        4155 -> {
            f.dVar42 = -(5.5)
            47
        }
        4156 -> {
            if ((b((5.5) <= (f.fVar55))) != 0) 4155 else 47
        }
        4157 -> {
            if ((b((readF32(f.param_1.plus(8))) <= (60.0))) != 0) 4154 else 4156
        }
        4158 -> {
            if ((b(((b(((b(((b((6.0) < (f.fVar36))) != 0) && ((b((6.0) < (readF32(f.param_1.plus(0x1d4))))) != 0))) != 0) && ((b((5.3) < (f.dVar39))) != 0))) != 0) && ((b(((b(((b((f.fVar26) < (DAT_0012cca8))) != 0) && ((b(((b(((b((f.dVar32) <= (0.85))) != 0) || ((b((f.fVar27) <= (11.0))) != 0))) != 0) || ((b((3.5) <= (readF32(f.param_1.plus(0x178))))) != 0))) != 0))) != 0) && ((b(((b(((b((f.fVar35) <= (60.0))) != 0) || ((b((f.fVar27) <= (10.5))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1d4))) <= (6.5))) != 0))) != 0))) != 0))) != 0) 4157 else 4148
        }
        4159 -> {
            50
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep130(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4160 -> {
            f.dVar42 = -(4.5)
            4159
        }
        4161 -> {
            48
        }
        4162 -> {
            if ((b((DAT_0012cf18) < (f.dVar39))) != 0) 4161 else 4160
        }
        4163 -> {
            if ((b((f.fVar27) < (10.0))) != 0) 4162 else 4158
        }
        4164 -> {
            54
        }
        4165 -> {
            f.dVar42 = ARR_0012d070[b((f.fVar55) < (5.5))]
            4164
        }
        4166 -> {
            if ((b(((b((f.fVar27) <= (10.5))) != 0) || ((b((readF32(f.param_1.plus(0x1d4))) <= (6.5))) != 0))) != 0) 4165 else 4148
        }
        4167 -> {
            if ((b(((b(((b((DAT_0012ce18) <= (f.fVar26))) != 0) || ((b(((b((f.fVar35) <= (72.0))) != 0) || ((b((1.0) <= (f.fVar25))) != 0))) != 0))) != 0) || ((b((60.0) <= (readF32(f.param_1.plus(8))))) != 0))) != 0) 4163 else 4166
        }
        4168 -> {
            if ((b(((b((f.fVar55) <= (5.0))) != 0) || ((b((60.0) <= (f.fVar35))) != 0))) != 0) 4167 else 4147
        }
        4169 -> {
            f.fVar35 = f32(readF32(f.param_1.plus(0x18c)))
            4168
        }
        4170 -> {
            if ((b(((b((f.fVar71) < (8.0))) != 0) && ((b(((b(((b(((b((4.5) < (f.fVar24))) != 0) && ((b((DAT_0012ce60) < (f.dVar39))) != 0))) != 0) && ((b((4.3) < (readF32(f.param_1.plus(0x274))))) != 0))) != 0) && ((run { run { f.fVar27 = f32(readF32(f.param_1.plus(0x22c))); f32(readF32(f.param_1.plus(0x22c))) }; b((f.fVar27) < (13.0)) }) != 0))) != 0))) != 0) 4169 else 4140
        }
        4171 -> {
            f.fVar25 = f32(((f.fVar54) - (f.fVar55)))
            4170
        }
        4172 -> {
            f.fVar26 = f32(((f.fVar71) - (f.fVar55)))
            4171
        }
        4173 -> {
            f.fVar71 = f32(readF32(f.param_1.plus(0x230)))
            4172
        }
        4174 -> {
            f.dVar31 = ((f.dVar62) * (DAT_0012ce38))
            3995
        }
        4175 -> {
            58
        }
        4176 -> {
            if ((b(((b(((b(((b((8.5) < (f.fVar36))) != 0) && ((b((f.dVar48) < (7.8))) != 0))) != 0) || ((b(((b((f.fVar60) < (2.0))) != 0) && ((b((39.0) < (f.fVar71))) != 0))) != 0))) != 0) || ((b(((b(((b(((b((f.fVar36) < (8.5))) != 0) || ((b((readF32(f.param_1.plus(0x274))) < (3.5))) != 0))) != 0) && ((b((39.0) < (f.fVar71))) != 0))) != 0) || ((b(((b(((b((8.2) < (f.dVar33))) != 0) && ((b((8.2) < (f.dVar48))) != 0))) != 0) && ((b((f.fVar60) < (2.0))) != 0))) != 0))) != 0))) != 0) 4175 else 4174
        }
        4177 -> {
            if ((b(((b(((b(((b((f.dVar32) <= (DAT_0012ce40))) != 0) || ((b((f.dVar33) <= (DAT_0012cd18))) != 0))) != 0) || ((run { run { f.dVar48 = readF32(f.param_1.plus(0x1d4)); readF32(f.param_1.plus(0x1d4)) }; b((f.dVar48) <= (DAT_0012cd18)) }) != 0))) != 0) || ((b(((b(((b((f.fVar78) <= (3.0))) != 0) || ((run { run { f.fVar71 = f32(readF32(f.param_1.plus(0x18c))); f32(readF32(f.param_1.plus(0x18c))) }; b((48.0) <= (f.fVar71)) }) != 0))) != 0) || ((b(((b((3.9) <= (f.dVar31))) != 0) || ((b(((b((readF32(f.param_1.plus(0x178))) <= (2.4))) != 0) || ((b((((f.fVar24) - (f.fVar78))) <= (DAT_0012cdf0))) != 0))) != 0))) != 0))) != 0))) != 0) 4173 else 4176
        }
        4178 -> {
            f.dVar33 = f.fVar36
            4177
        }
        4179 -> {
            69
        }
        4180 -> {
            f.fVar22 = f32(f32(f.dVar31))
            4179
        }
        4181 -> {
            f.dVar31 = ((f.dVar62) * (DAT_0012ce38))
            45
        }
        4182 -> {
            if ((b(((b(((b(((b(((b((8.5) < (f.fVar36))) != 0) && ((b((8.5) < (readF32(f.param_1.plus(0x1d4))))) != 0))) != 0) && ((b(((b((DAT_0012ce40) < (f.dVar32))) != 0) && ((b(((b(((b((7.8) < (f.dVar39))) != 0) && ((b((6.0) < (f.fVar78))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x18c))) < (72.0))) != 0))) != 0))) != 0))) != 0) && ((b((3.9) < (readF32(f.param_1.plus(0x274))))) != 0))) != 0) || ((b(((b(((b(((b((7.5) < (f.fVar36))) != 0) && ((b((7.5) < (readF32(f.param_1.plus(0x1d4))))) != 0))) != 0) && ((b(((b((8.0) < (f.fVar55))) != 0) && ((b(((b((9.0) < (f.fVar78))) != 0) && ((b((readF32(f.param_1.plus(0x18c))) < (42.0))) != 0))) != 0))) != 0))) != 0) && ((b((4.5) < (readF32(f.param_1.plus(0x274))))) != 0))) != 0))) != 0) 4181 else 4178
        }
        4183 -> {
            f.fVar36 = f32(readF32(f.param_1.plus(0x1d8)))
            4182
        }
        4184 -> {
            f.fVar22 = f32(f32(((f.dVar31) + (f.dVar62))))
            69
        }
        4185 -> {
            f.dVar31 = ((((f.dVar31) + (-(3.5)))) / (f.dVar31))
            64
        }
        4186 -> {
            69
        }
        4187 -> {
            f.fVar22 = f32(((f.fVar40) + (f.fVar78)))
            4186
        }
        4188 -> {
            f.fVar78 = f32(((((f.fVar78) + (-(3.0)))) / (f.fVar78)))
            63
        }
        4189 -> {
            58
        }
        4190 -> {
            if ((b((f.fVar78) <= (3.0))) != 0) 4189 else 4188
        }
        4191 -> {
            if ((b((f.fVar78) <= (3.5))) != 0) 4190 else 4185
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep131(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4192 -> {
            45
        }
        4193 -> {
            f.dVar31 = ((f.dVar31) + (f.dVar62))
            4192
        }
        4194 -> {
            f.dVar31 = ((((f.dVar31) + (-(3.9)))) / (f.dVar31))
            62
        }
        4195 -> {
            if ((b((3.9) < (f.dVar31))) != 0) 4194 else 4191
        }
        4196 -> {
            44
        }
        4197 -> {
            if ((b(((b(((b(((b(((b(((b((84.0) <= (readF32(f.param_1.plus(8))))) != 0) || ((b((readF32(f.param_1.plus(0x1d8))) <= (8.0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1d4))) <= (8.0))) != 0))) != 0) || ((b(((b((4.5) <= (f.fVar78))) != 0) || ((b((f.dVar31) <= (2.8))) != 0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x178))) <= (DAT_0012cca8))) != 0))) != 0) || ((b((39.0) <= (readF32(f.param_1.plus(0x18c))))) != 0))) != 0) 4196 else 4195
        }
        4198 -> {
            58
        }
        4199 -> {
            60
        }
        4200 -> {
            f.dVar42 = -(2.8)
            4199
        }
        4201 -> {
            if ((b(((b((8.5) <= (readF32(f.param_1.plus(0x1d8))))) != 0) || ((b((readF32(f.param_1.plus(0x18c))) <= (39.0))) != 0))) != 0) 4200 else 4198
        }
        4202 -> {
            if ((b(((b(((b((readF32(f.param_1.plus(8))) < (60.0))) != 0) && ((b((7.8) < (readF32(f.param_1.plus(0x1d8))))) != 0))) != 0) && ((b(((b(((b((f.fVar78) < (3.5))) != 0) && ((b(((b((3.0) < (f.fVar78))) != 0) && ((b((7.8) < (readF32(f.param_1.plus(0x1d4))))) != 0))) != 0))) != 0) && ((b((2.8) < (readF32(f.param_1.plus(0x178))))) != 0))) != 0))) != 0) 4201 else 4197
        }
        4203 -> {
            if ((b((f.dVar32) <= (DAT_0012ce18))) != 0) 44 else 4202
        }
        4204 -> {
            f.dVar31 = f.fVar78
            4203
        }
        4205 -> {
            f.dVar32 = f.fVar60
            4204
        }
        4206 -> {
            f.fVar60 = f32(((f.fVar60) - (f.fVar78)))
            4205
        }
        4207 -> {
            f.fVar78 = f32(readF32(f.param_1.plus(0x170)))
            4206
        }
        4208 -> {
            f.fVar22 = f32(f32(((f.dVar32) + (f.dVar62))))
            69
        }
        4209 -> {
            f.dVar32 = ((((f.dVar32) + (-(3.8)))) / (f.dVar32))
            65
        }
        4210 -> {
            47
        }
        4211 -> {
            58
        }
        4212 -> {
            writeF32(f.param_1.plus(0x208), f32(f.fVar22))
            4211
        }
        4213 -> {
            f.fVar22 = f32(f32(((((((f.dVar39) + (DAT_0012cf40))) / (f.dVar39))) + (f.dVar62))))
            4212
        }
        4214 -> {
            if ((b((6.8) < (f.fVar78))) != 0) 4213 else 4210
        }
        4215 -> {
            58
        }
        4216 -> {
            if ((b(((b(((b(((b((7.8) <= (f.fVar78))) != 0) || ((b((f.dVar39) <= (DAT_0012cf18))) != 0))) != 0) || ((b(((b((f.fVar25) <= (48.0))) != 0) || ((b(((b((7.8) <= (readF32(f.param_1.plus(0x1d8))))) != 0) || ((b((0.3) < (f.fVar71))) != 0))) != 0))) != 0))) != 0) || ((b((7.0) < (readF32(f.param_1.plus(0x1d4))))) != 0))) != 0) 4215 else 4214
        }
        4217 -> {
            if ((b(((b((4.5) <= (f.fVar36))) != 0) || ((b(((b(((b((f.dVar32) <= (3.8))) != 0) || ((b((((f.fVar60) - (f.fVar36))) <= (DAT_0012cc40))) != 0))) != 0) || ((b((66.0) <= (f.fVar25))) != 0))) != 0))) != 0) 4216 else 4209
        }
        4218 -> {
            f.fVar22 = f32(f32(((f.dVar42) + (f.dVar62))))
            69
        }
        4219 -> {
            f.dVar42 = ((((f.fVar24) + (-(4.5)))) / (f.fVar24))
            66
        }
        4220 -> {
            if ((b(((b((f.fVar24) <= (5.0))) != 0) || ((b((f.dVar31) <= (5.6))) != 0))) != 0) 4217 else 4219
        }
        4221 -> {
            f.fVar22 = f32(f32(((f.dVar31) + (f.dVar62))))
            69
        }
        4222 -> {
            f.dVar31 = ((((f.dVar42) + (f.dVar31))) / (f.dVar31))
            67
        }
        4223 -> {
            f.dVar42 = -(5.3)
            4222
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep132(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4224 -> {
            if ((b(!((f.bVar12) != 0))) != 0) 4223 else 4222
        }
        4225 -> {
            f.bVar12 = b((b((f.fVar23) < (0.6))) != 0)
            4224
        }
        4226 -> {
            if ((b(((b((f.fVar71) < (0.5))) != 0) && ((run { run { f.bVar12 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar23).isNaN())) != 0)) }) != 0))) != 0) 4225 else 4224
        }
        4227 -> {
            f.bVar12 = b((0) != 0)
            4226
        }
        4228 -> {
            f.dVar42 = -(5.1)
            4227
        }
        4229 -> {
            if ((b((f.fVar54) <= (6.0))) != 0) 4228 else 4227
        }
        4230 -> {
            f.dVar42 = -(5.5)
            4229
        }
        4231 -> {
            58
        }
        4232 -> {
            if ((b(((b((f.fVar36) < (5.0))) != 0) && ((b((7.0) < (readF32(f.param_1.plus(0x1d4))))) != 0))) != 0) 4231 else 4230
        }
        4233 -> {
            f.fVar22 = f32(((f.fVar40) + (f.fVar36)))
            69
        }
        4234 -> {
            f.fVar36 = f32(((2.0) / (f.fVar36)))
            68
        }
        4235 -> {
            if ((b(((b((readF32(f.param_1.plus(0x150))) <= (15.0))) != 0) || ((b((f.fVar36) <= (6.0))) != 0))) != 0) 4232 else 4234
        }
        4236 -> {
            if ((b(((b(((b((f.dVar32) <= (DAT_0012ce60))) != 0) || ((b((0.6) <= (kotlin.math.abs(f.fVar71)))) != 0))) != 0) || ((b(((b((8.0) <= (f.fVar78))) != 0) || ((b((f.dVar31) <= (5.6))) != 0))) != 0))) != 0) 4220 else 4235
        }
        4237 -> {
            f.dVar31 = f.fVar54
            4236
        }
        4238 -> {
            f.dVar32 = f.fVar36
            4237
        }
        4239 -> {
            43
        }
        4240 -> {
            if ((b(((b(((b((DAT_0012cdc0) <= (f.fVar71))) != 0) || ((b((f.fVar78) <= (6.6))) != 0))) != 0) || ((b(((b((f.fVar60) <= (f.fVar24))) != 0) || ((b(((b(((b((6.0) <= (f.fVar24))) != 0) || ((run { run { f.fVar25 = f32(readF32(f.param_1.plus(0x18c))); f32(readF32(f.param_1.plus(0x18c))) }; b((f.fVar25) <= (66.0)) }) != 0))) != 0) || ((b((10.0) <= (readF32(f.param_1.plus(0x22c))))) != 0))) != 0))) != 0))) != 0) 4239 else 4238
        }
        4241 -> {
            f.fVar71 = f32(((f.fVar24) - (f.fVar36)))
            4240
        }
        4242 -> {
            f.fVar36 = f32(readF32(f.param_1.plus(0x170)))
            4241
        }
        4243 -> {
            if ((b(((b(((b((1.0) <= (f.fVar23))) != 0) || ((run { run { f.fVar78 = f32(readF32(f.param_1.plus(0x230))); f32(readF32(f.param_1.plus(0x230))) }; b((2.0) <= (((f.fVar78) - (f.fVar55)))) }) != 0))) != 0) || ((b((5.5) <= (((readF32(f.param_1.plus(0x150))) - (f.fVar24))))) != 0))) != 0) 43 else 4242
        }
        4244 -> {
            f.dVar42 = DAT_0012cf20
            4243
        }
        4245 -> {
            f.dVar62 = f.fVar40
            4244
        }
        4246 -> {
            f.fVar23 = f32(((f.fVar60) - (f.fVar24)))
            4245
        }
        4247 -> {
            f.fVar24 = f32(readF32(f.param_1.plus(0x154)))
            4246
        }
        4248 -> {
            f.fVar60 = f32(readF32(f.param_1.plus(0x13c)))
            4247
        }
        4249 -> {
            58
        }
        4250 -> {
            if ((b(((b(((b((f.dVar53) <= (11.2))) != 0) && ((b((f.param_12) <= (10.5))) != 0))) != 0) || ((b((2) < (readI32(f.param_1.plus(0x210))))) != 0))) != 0) 4249 else 4248
        }
        4251 -> {
            f.fVar57 = f32(readF32(f.param_1.plus(0x24c)))
            3984
        }
        4252 -> {
            f.fVar35 = f32(readF32(f.param_1.plus(0x248)))
            4251
        }
        4253 -> {
            70
        }
        4254 -> {
            if ((b((f.iVar15) == (1))) != 0) 4253 else 71
        }
        4255 -> {
            if ((b(((b(((b((f.iVar16) == (0))) != 0) && ((b((f.iVar15) == (0))) != 0))) != 0) && ((b(uLt(((f.param_14) - (0x361)), 0x7e0))) != 0))) != 0) 4250 else 4254
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep133(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4256 -> {
            f.iVar15 = readI32(f.param_1.plus(0x174))
            4255
        }
        4257 -> {
            f.fVar22 = f32(f.fVar40)
            4256
        }
        4258 -> {
            writeI32(f.param_1.plus(0x210), 1)
            4257
        }
        4259 -> {
            writeF32(f.param_1.plus(0x208), f32(f.fVar40))
            4258
        }
        4260 -> {
            if ((b(((b(((b((readI32(f.param_1.plus(0x174))) == (0))) != 0) && ((b(((b(((run { run { f.fVar23 = f32(((f.fVar55) + (((((readF32(f.param_1.plus(0x230))) - (f.fVar54))) - (f.fVar54))))); f32(((f.fVar55) + (((((readF32(f.param_1.plus(0x230))) - (f.fVar54))) - (f.fVar54))))) }; b(((b((f.dVar39) < (5.3))) != 0) && ((b((0.5) < (f.fVar23))) != 0)) }) != 0) && ((b((10.0) < (readF32(f.param_1.plus(0x22c))))) != 0))) != 0) || ((b(((b(((b((f.dVar39) < (5.3))) != 0) && ((b((0.3) < (f.fVar23))) != 0))) != 0) && ((b((12.0) < (readF32(f.param_1.plus(0x22c))))) != 0))) != 0))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x170))) < (3.0))) != 0) && ((b((66.0) < (readF32(f.param_1.plus(0x18c))))) != 0))) != 0))) != 0) 4259 else 4256
        }
        4261 -> {
            f.fVar22 = f32(f.fVar40)
            4256
        }
        4262 -> {
            writeF32(f.param_1.plus(0x208), f32(f.fVar40))
            4261
        }
        4263 -> {
            if ((b(((b((readF32(f.param_1.plus(0x1d8))) <= (8.5))) != 0) || ((b(((b((readF32(f.param_1.plus(0x18c))) <= (72.0))) != 0) || ((b((readI32(f.param_1.plus(0x174))) != (0))) != 0))) != 0))) != 0) 4260 else 4262
        }
        4264 -> {
            if ((b(((b((f.fVar40) < (f.fVar22))) != 0) && ((b((readI32(f.param_1.plus(0x210))) < (2))) != 0))) != 0) 4263 else 4256
        }
        4265 -> {
            f.dVar39 = f.fVar55
            4264
        }
        4266 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x20c)))
            4265
        }
        4267 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x208)))
            4266
        }
        4268 -> {
            f.local_178 = f.param_1.plus(0x1fc)
            4267
        }
        4269 -> {
            41
        }
        4270 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4269
        }
        4271 -> {
            if ((b(((b((readI32(f.param_1.plus(0x174))) == (0))) != 0) && ((b((f.iVar19) < (1))) != 0))) != 0) 8 else 42
        }
        4272 -> {
            f.iVar16 = f.iVar21
            4271
        }
        4273 -> {
            18
        }
        4274 -> {
            if ((b((0xb3) < (f.param_14))) != 0) 4273 else 7
        }
        4275 -> {
            f.bVar10 = b((0) != 0)
            6
        }
        4276 -> {
            f.iVar21 = readI32(f.param_1.plus(0x254))
            4275
        }
        4277 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.fVar40) * (f.dVar39)))))
            5
        }
        4278 -> {
            f.dVar39 = DAT_0012ce78
            4
        }
        4279 -> {
            f.bVar7 = b((1) != 0)
            4278
        }
        4280 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x20c)))
            4279
        }
        4281 -> {
            14
        }
        4282 -> {
            if ((b(((b((0x11f) < (f.param_14))) != 0) || ((b((f.iVar19) != (1))) != 0))) != 0) 4281 else 4280
        }
        4283 -> {
            f.bVar7 = b((b((f.param_14) < (0x120))) != 0)
            4282
        }
        4284 -> {
            f.bVar12 = b((b((f.iVar19) == (1))) != 0)
            4283
        }
        4285 -> {
            f.iVar19 = readI32(f.param_1.plus(0x1fc))
            4284
        }
        4286 -> {
            writeI32(f.param_1.plus(0x1fc), 0)
            3
        }
        4287 -> {
            if ((b(((b((3.5) < (f.fVar40))) != 0) && ((b((((readF32(f.param_1.plus(0x1d8))) - (readF32(f.param_1.plus(0x1d4))))) <= (1.0))) != 0))) != 0) 4286 else 3
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep134(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4288 -> {
            1
        }
        4289 -> {
            if ((b((0x240) < (f.param_14))) != 0) 4288 else 2
        }
        4290 -> {
            11
        }
        4291 -> {
            if ((b(((b(((b(((b((DAT_0012cca8) < (f.fVar22))) != 0) && ((b((f.param_12) < (11.5))) != 0))) != 0) && ((b((0.0) < (f.param_12))) != 0))) != 0) && ((b((f.param_14) < (0x360))) != 0))) != 0) 4290 else 4289
        }
        4292 -> {
            13
        }
        4293 -> {
            writeI32(f.param_1.plus(0x210), 1)
            4292
        }
        4294 -> {
            writeI32(f.param_1.plus(0x254), 1)
            4293
        }
        4295 -> {
            if ((b(((b((((readF32(f.param_1.plus(0x13c))) - (readF32(f.param_1.plus(0x170))))) <= (2.0))) != 0) || ((b((60.0) <= (f.fVar24))) != 0))) != 0) 4294 else 4292
        }
        4296 -> {
            writeI32(f.param_1.plus(0x210), 2)
            4292
        }
        4297 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((((f.dVar39) + (1.0))) * (readF32(f.param_1.plus(0x20c)))))))
            4292
        }
        4298 -> {
            writeI32(f.param_1.plus(0x210), f.uVar30)
            4297
        }
        4299 -> {
            f.dVar39 = (((((f.param_14) / (0x120))).toDouble()) * (DAT_0012ce70))
            4298
        }
        4300 -> {
            f.uVar30 = 2
            4299
        }
        4301 -> {
            f.uVar30 = 1
            4299
        }
        4302 -> {
            if ((b((36.0) <= (readF32(f.param_1.plus(0x18c))))) != 0) 4300 else 4301
        }
        4303 -> {
            if ((f.bVar7) != 0) 4296 else 4302
        }
        4304 -> {
            writeI32(f.param_1.plus(0x254), 1)
            4303
        }
        4305 -> {
            f.bVar7 = b((b((DAT_0012ccb8) <= (((readF32(f.param_1.plus(4))) / (f.fVar40))))) != 0)
            4304
        }
        4306 -> {
            if ((b(((b((0.75) <= (((f.fVar23) / (f.fVar40))))) != 0) || ((b((readI32(f.param_1.plus(0x174))) != (0))) != 0))) != 0) 4295 else 4305
        }
        4307 -> {
            if ((b(((b(((b(((b(((b((readF32(f.param_1.plus(0x1d8))) <= (8.5))) != 0) && ((b((48.0) <= (f.fVar24))) != 0))) != 0) || ((b((84.0) <= (f.fVar24))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x170))) <= (DAT_0012cde0))) != 0) || ((b((42.0) <= (readF32(f.param_1.plus(0x18c))))) != 0))) != 0))) != 0) && ((b(((b(((b(((b((readF32(f.param_1.plus(0x1d8))) <= (8.0))) != 0) || ((b((60.0) <= (f.fVar24))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x170))) <= (DAT_0012cdf8))) != 0))) != 0) || ((b(((b((48.0) <= (readF32(f.param_1.plus(0x18c))))) != 0) || ((b((((readF32(f.param_1.plus(0x13c))) - (readF32(f.param_1.plus(0x170))))) <= (DAT_0012cca8))) != 0))) != 0))) != 0))) != 0) 4306 else 4292
        }
        4308 -> {
            f.fVar24 = f32(readF32(f.param_1.plus(8)))
            4307
        }
        4309 -> {
            12
        }
        4310 -> {
            2
        }
        4311 -> {
            if ((b((f.param_14) < (0x360))) != 0) 4310 else 4309
        }
        4312 -> {
            if ((b(((b(((b((f.fVar40) <= (f.fVar23))) != 0) || ((b((((f.fVar40) - (f.fVar23))) <= (0.5))) != 0))) != 0) || ((b((((((f.fVar40) - (f.fVar23))) / (f.fVar40))) <= (DAT_0012cc98))) != 0))) != 0) 4311 else 4308
        }
        4313 -> {
            f.fVar23 = f32(readF32(f.param_1))
            4312
        }
        4314 -> {
            11
        }
        4315 -> {
            if ((b((f.param_14) < (0x360))) != 0) 4314 else 1
        }
        4316 -> {
            if ((b((f.fVar40) < (3.5))) != 0) 4315 else 4291
        }
        4317 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x178)))
            4316
        }
        4318 -> {
            11
        }
        4319 -> {
            if ((b(((b(((b(((b(((f.bVar7) != 0) && ((b((0.0) < (f.fVar55))) != 0))) != 0) && ((b((f.fVar55) < (5.8))) != 0))) != 0) && ((b(((b((13.0) < (readF32(f.param_1.plus(0x22c))))) != 0) && ((b((f.param_14) < (0x360))) != 0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x1d4))) < (DAT_0012ce68))) != 0))) != 0) 4318 else 4317
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep135(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4320 -> {
            10
        }
        4321 -> {
            if ((b(((b((0.7) < (((f.fVar54) - (f.fVar55))))) != 0) && ((b(((b(((b(((b((f.fVar55) < (6.0))) != 0) && ((b((2.0) < (((((readF32(f.param_1.plus(0x230))) - (f.fVar54))) / (((f.fVar54) - (f.fVar55))))))) != 0))) != 0) && ((b((f.param_14) < (0x360))) != 0))) != 0) && ((b((0.0) < (f.fVar55))) != 0))) != 0))) != 0) 4320 else 4319
        }
        4322 -> {
            f.bVar11 = b((0) != 0)
            0
        }
        4323 -> {
            f.bVar7 = b((0) != 0)
            4322
        }
        4324 -> {
            f.fVar55 = f32(readF32(f.param_1.plus(0x234)))
            4323
        }
        4325 -> {
            9
        }
        4326 -> {
            f.bVar11 = b((0) != 0)
            4325
        }
        4327 -> {
            if ((b((5) < (f.param_14))) != 0) 4326 else 4324
        }
        4328 -> {
            9
        }
        4329 -> {
            f.bVar11 = b((1) != 0)
            4328
        }
        4330 -> {
            writeI32(f.param_1.plus(0x1fc), 1)
            4328
        }
        4331 -> {
            writeI32(f.param_1.plus(0x210), 1)
            4330
        }
        4332 -> {
            writeI32(f.param_1.plus(0x254), 1)
            4331
        }
        4333 -> {
            if ((b((42.0) <= (readF32(f.param_1.plus(0x18c))))) != 0) 4332 else 4328
        }
        4334 -> {
            f.bVar11 = b((1) != 0)
            4333
        }
        4335 -> {
            if ((b(((b(((b((readF32(f.param_1.plus(4))) <= (readF32(f.param_1)))) != 0) || ((b((((readF32(f.param_1.plus(4))) / (readF32(f.param_1)))) <= (1.2))) != 0))) != 0) || ((b((9.0) <= (readF32(f.param_1.plus(0x1d8))))) != 0))) != 0) 4329 else 4334
        }
        4336 -> {
            if ((b(uLt(((f.param_14) - (0x121)), 0x11f))) != 0) 4335 else 4327
        }
        4337 -> {
            f.bVar8 = b((b((0x120) < (f.param_14))) != 0)
            4336
        }
        4338 -> {
            f.bVar9 = b((b((f.param_14) < (0x240))) != 0)
            4337
        }
        4339 -> {
            f.iVar16 = f.iVar21
            42
        }
        4340 -> {
            writeF32(f.param_1.plus(0x208), f32(f.fVar22))
            4339
        }
        4341 -> {
            42
        }
        4342 -> {
            if ((b((readF32(f.param_1.plus(0x208))) < (f.fVar22))) != 0) 4341 else 41
        }
        4343 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4342
        }
        4344 -> {
            8
        }
        4345 -> {
            if ((b((readI32(f.param_1.plus(0x210))) != (2))) != 0) 4344 else 4343
        }
        4346 -> {
            42
        }
        4347 -> {
            if ((b(((b((0) < (f.iVar19))) != 0) || ((b((f.iVar15) != (0))) != 0))) != 0) 4346 else 4345
        }
        4348 -> {
            42
        }
        4349 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4348
        }
        4350 -> {
            f.dVar39 = kotlin.math.exp(((((((f.dVar39) + (-(11.5)))) * (DAT_0012cea0))) * (f.fVar22)))
            4349
        }
        4351 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4350
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep136(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4352 -> {
            36
        }
        4353 -> {
            f.dVar39 = f.fVar40
            4352
        }
        4354 -> {
            f.fVar40 = f32(((f.param_12) + (-(11.0))))
            40
        }
        4355 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4354
        }
        4356 -> {
            37
        }
        4357 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4356
        }
        4358 -> {
            38
        }
        4359 -> {
            if ((b((f.param_12) <= (9.0))) != 0) 4358 else 4357
        }
        4360 -> {
            if ((b((f.param_12) <= (10.0))) != 0) 4359 else 4355
        }
        4361 -> {
            if ((b((f.param_12) <= (11.0))) != 0) 4360 else 4351
        }
        4362 -> {
            if ((b(((b((f.iVar15) == (0))) != 0) && ((b(((b((f.fVar54) <= (8.0))) != 0) || ((b((readF32(f.param_1.plus(0x170))) <= (8.0))) != 0))) != 0))) != 0) 4361 else 4348
        }
        4363 -> {
            if ((b(((b(((b((f.param_13) == (0.5))) != 0) && ((b((f.param_12) < (11.0))) != 0))) != 0) && ((b((0xc60) < (f.param_14))) != 0))) != 0) 4362 else 4347
        }
        4364 -> {
            42
        }
        4365 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4364
        }
        4366 -> {
            f.dVar39 = kotlin.math.exp(((((f.dVar39) * (DAT_0012cea0))) * (f.fVar22)))
            4365
        }
        4367 -> {
            f.dVar39 = ((f.dVar39) + (-(11.5)))
            39
        }
        4368 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4367
        }
        4369 -> {
            f.dVar39 = ((f.param_12) + (-(10.0)))
            39
        }
        4370 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4369
        }
        4371 -> {
            40
        }
        4372 -> {
            f.fVar40 = f32(((f.param_12) + (-(9.0))))
            4371
        }
        4373 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4372
        }
        4374 -> {
            f.fVar40 = f32(((f.param_12) + (-(8.0))))
            4371
        }
        4375 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4374
        }
        4376 -> {
            42
        }
        4377 -> {
            writeI32(f.param_1.plus(0x208), readI32(f.param_1.plus(0x20c)))
            4376
        }
        4378 -> {
            if ((b((f.param_12) <= (7.0))) != 0) 4377 else 4375
        }
        4379 -> {
            if ((b((8.0) < (f.param_12))) != 0) 4373 else 4378
        }
        4380 -> {
            if ((b((f.param_12) <= (9.0))) != 0) 4379 else 4370
        }
        4381 -> {
            35
        }
        4382 -> {
            f.fVar40 = f32(((f.param_12) + (-(11.0))))
            4381
        }
        4383 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4382
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep137(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4384 -> {
            if ((b((10.0) < (f.param_12))) != 0) 4383 else 4380
        }
        4385 -> {
            if ((b((11.0) < (f.param_12))) != 0) 4368 else 4384
        }
        4386 -> {
            if ((b(((b(((b(((b((3.0) < (f.fVar22))) != 0) && ((b((f.param_11) < (14.5))) != 0))) != 0) && ((b((f.param_12) < (11.5))) != 0))) != 0) && ((b(((b((f.param_13) == (0.5))) != 0) && ((b((f.iVar15) == (0))) != 0))) != 0))) != 0) 4385 else 4363
        }
        4387 -> {
            42
        }
        4388 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4387
        }
        4389 -> {
            f.dVar39 = kotlin.math.exp(((((f.fVar40) * (DAT_0012cea0))) * (f.fVar22)))
            4388
        }
        4390 -> {
            f.fVar40 = f32(((f.param_12) + (-(8.0))))
            4389
        }
        4391 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4390
        }
        4392 -> {
            33
        }
        4393 -> {
            if ((b((f.param_12) <= (7.0))) != 0) 4392 else 4391
        }
        4394 -> {
            f.fVar40 = f32(((f.param_12) + (-(9.0))))
            4389
        }
        4395 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4394
        }
        4396 -> {
            if ((b((f.param_12) <= (8.0))) != 0) 4393 else 4395
        }
        4397 -> {
            36
        }
        4398 -> {
            f.dVar39 = ((f.param_12) + (-(10.0)))
            4397
        }
        4399 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            37
        }
        4400 -> {
            if ((b((9.0) < (f.param_12))) != 0) 4399 else 38
        }
        4401 -> {
            40
        }
        4402 -> {
            f.fVar40 = f32(((f.param_12) + (-(11.0))))
            4401
        }
        4403 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4402
        }
        4404 -> {
            if ((b((10.0) < (f.param_12))) != 0) 4403 else 4400
        }
        4405 -> {
            35
        }
        4406 -> {
            f.fVar40 = f32(((f.param_12) + (-(12.0))))
            4405
        }
        4407 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4406
        }
        4408 -> {
            if ((b((11.0) < (f.param_12))) != 0) 4407 else 4404
        }
        4409 -> {
            if ((b(((b((f.fVar54) <= (8.0))) != 0) || ((b((readF32(f.param_1.plus(0x170))) <= (8.0))) != 0))) != 0) 4408 else 4387
        }
        4410 -> {
            if ((b(((b(((b(((b((f.param_12) < (10.5))) != 0) && ((b((DAT_0012ce10) < (f.dVar31))) != 0))) != 0) && ((b((f.param_11) < (14.5))) != 0))) != 0) && ((b(((b(((b((DAT_0012cc98) < (kotlin.math.abs(((f.fVar40) + (f.param_12)))))) != 0) && ((b((f.param_13) == (0.5))) != 0))) != 0) && ((b(((b((readI32(f.param_1.plus(0x210))) == (0))) != 0) && ((b((f.iVar15) == (0))) != 0))) != 0))) != 0))) != 0) 4409 else 4386
        }
        4411 -> {
            42
        }
        4412 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4411
        }
        4413 -> {
            f.dVar39 = kotlin.math.exp(((((f.dVar39) * (DAT_0012cea0))) * (f.fVar22)))
            4412
        }
        4414 -> {
            f.dVar39 = ((f.dVar39) + (-(11.5)))
            36
        }
        4415 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4414
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep138(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4416 -> {
            40
        }
        4417 -> {
            f.fVar40 = f32(((f.param_12) + (-(11.0))))
            4416
        }
        4418 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4417
        }
        4419 -> {
            if ((b((f.param_12) < (10.5))) != 0) 4418 else 4415
        }
        4420 -> {
            26
        }
        4421 -> {
            f.dVar39 = ((f.dVar39) + (f.dVar42))
            4420
        }
        4422 -> {
            f.dVar42 = -(9.2)
            4421
        }
        4423 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4422
        }
        4424 -> {
            33
        }
        4425 -> {
            32
        }
        4426 -> {
            f.dVar39 = ((f.dVar39) + (-(8.2)))
            4425
        }
        4427 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4426
        }
        4428 -> {
            if ((b((7.0) < (f.param_12))) != 0) 4427 else 4424
        }
        4429 -> {
            if ((b((f.param_12) <= (8.0))) != 0) 4428 else 4423
        }
        4430 -> {
            f.dVar42 = -(9.5)
            4421
        }
        4431 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4430
        }
        4432 -> {
            42
        }
        4433 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4432
        }
        4434 -> {
            f.dVar39 = kotlin.math.exp(((((((f.param_12) + (-(10.0)))) * (DAT_0012cea0))) * (f.fVar22)))
            4433
        }
        4435 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4434
        }
        4436 -> {
            29
        }
        4437 -> {
            f.dVar39 = ((f.dVar39) + (-(10.2)))
            4436
        }
        4438 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4437
        }
        4439 -> {
            if ((b(((b((f.dVar53) <= (DAT_0012cec8))) != 0) && ((b((f.dVar42) <= (DAT_0012ced0))) != 0))) != 0) 4438 else 4435
        }
        4440 -> {
            if ((b((9.5) <= (f.param_12))) != 0) 4439 else 4431
        }
        4441 -> {
            if ((b((f.param_12) <= (9.0))) != 0) 4429 else 4440
        }
        4442 -> {
            if ((b((f.param_12) <= (10.0))) != 0) 4441 else 4419
        }
        4443 -> {
            39
        }
        4444 -> {
            f.dVar39 = f.fVar40
            4443
        }
        4445 -> {
            f.fVar40 = f32(((f.param_12) + (-(12.0))))
            35
        }
        4446 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4445
        }
        4447 -> {
            if ((b((11.0) < (f.param_12))) != 0) 4446 else 4442
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep139(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4448 -> {
            if ((b(((b((f.fVar54) <= (8.0))) != 0) || ((b((readF32(f.param_1.plus(0x170))) <= (8.0))) != 0))) != 0) 4447 else 4411
        }
        4449 -> {
            if ((b(((b(((b(((b(((b((f.param_12) < (11.0))) != 0) && ((b((3.0) < (f.fVar22))) != 0))) != 0) && ((b(((b((f.param_11) < (14.5))) != 0) || ((b(((b((f.dVar62) < (6.3))) != 0) && ((b((7.5) < (f.fVar23))) != 0))) != 0))) != 0))) != 0) && ((b((f.param_13) == (0.5))) != 0))) != 0) && ((b((f.iVar15) == (0))) != 0))) != 0) 4448 else 4410
        }
        4450 -> {
            42
        }
        4451 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4450
        }
        4452 -> {
            f.dVar39 = kotlin.math.exp(((((f.dVar39) * (DAT_0012cea0))) * (f.fVar22)))
            4451
        }
        4453 -> {
            f.dVar39 = ((f.param_10) + (-(12.0)))
            29
        }
        4454 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4453
        }
        4455 -> {
            31
        }
        4456 -> {
            if ((b(((b(((b((f.param_10) <= (11.5))) != 0) && ((b((10.5) <= (f.param_12))) != 0))) != 0) && ((b(((b((5.0) <= (f.fVar55))) != 0) || ((b((f.fVar23) <= (6.5))) != 0))) != 0))) != 0) 4455 else 4454
        }
        4457 -> {
            32
        }
        4458 -> {
            f.dVar39 = ((f.dVar53) + (-(12.2)))
            4457
        }
        4459 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4458
        }
        4460 -> {
            if ((b((11.5) <= (f.param_10))) != 0) 4459 else 4454
        }
        4461 -> {
            28
        }
        4462 -> {
            if ((b((11.5) <= (f.param_10))) != 0) 4461 else 4454
        }
        4463 -> {
            if ((b((10.2) <= (f.dVar39))) != 0) 4460 else 4462
        }
        4464 -> {
            27
        }
        4465 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4464
        }
        4466 -> {
            f.dVar42 = DAT_0012cea8
            28
        }
        4467 -> {
            if ((b(((b((DAT_0012cec0) < (f.dVar53))) != 0) && ((b((f.param_12) < (10.5))) != 0))) != 0) 4466 else 28
        }
        4468 -> {
            if ((b((12.0) < (f.param_10))) != 0) 4467 else 4463
        }
        4469 -> {
            if ((b(((b((f.dVar53) <= (DAT_0012ceb8))) != 0) || ((b((kotlin.math.abs(((f.fVar40) + (f.param_12)))) <= (0.3))) != 0))) != 0) 4456 else 4468
        }
        4470 -> {
            32
        }
        4471 -> {
            f.dVar39 = ((f.dVar53) + (f.dVar42))
            4470
        }
        4472 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            27
        }
        4473 -> {
            30
        }
        4474 -> {
            f.fVar40 = f32(((f.param_10) + (-(12.0))))
            4473
        }
        4475 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4474
        }
        4476 -> {
            if ((b((f.param_10) <= (11.5))) != 0) 4475 else 4472
        }
        4477 -> {
            if ((b(((b((f.param_12) < (10.5))) != 0) && ((b((((f.fVar55) - (readF32(f.param_1.plus(0x170))))) < (DAT_0012ccb8))) != 0))) != 0) 4476 else 4469
        }
        4478 -> {
            f.dVar42 = -(12.5)
            4477
        }
        4479 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4450
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep140(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4480 -> {
            f.dVar39 = kotlin.math.exp(((((f.dVar39) * (DAT_0012cea0))) * (f.fVar22)))
            4479
        }
        4481 -> {
            f.dVar39 = f.fVar40
            32
        }
        4482 -> {
            f.fVar40 = f32(((f.param_10) + (-(11.0))))
            30
        }
        4483 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4482
        }
        4484 -> {
            f.dVar39 = ((f.dVar53) + (-(11.5)))
            32
        }
        4485 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4484
        }
        4486 -> {
            if ((b((f.param_10) <= (10.5))) != 0) 4483 else 31
        }
        4487 -> {
            writeI32(f.param_1.plus(0x208), readI32(f.param_1.plus(0x20c)))
            4450
        }
        4488 -> {
            32
        }
        4489 -> {
            f.dVar39 = ((f.dVar53) + (-(10.5)))
            4488
        }
        4490 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4489
        }
        4491 -> {
            f.dVar39 = ((f.param_10) + (-(10.0)))
            4488
        }
        4492 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4491
        }
        4493 -> {
            if ((b((9.5) < (f.param_10))) != 0) 4490 else 4492
        }
        4494 -> {
            if ((b((9.0) < (f.param_10))) != 0) 4493 else 33
        }
        4495 -> {
            if ((b((10.0) < (f.param_10))) != 0) 4486 else 4494
        }
        4496 -> {
            if ((b((11.0) < (f.param_10))) != 0) 4478 else 4495
        }
        4497 -> {
            42
        }
        4498 -> {
            if ((b(((b(((b((12.0) < (f.param_10))) != 0) && ((b((10.5) < (f.param_12))) != 0))) != 0) || ((b(((b((8.0) < (f.fVar54))) != 0) && ((b((8.0) < (readF32(f.param_1.plus(0x170))))) != 0))) != 0))) != 0) 4497 else 4496
        }
        4499 -> {
            34
        }
        4500 -> {
            if ((b(((b(((b((14.5) <= (f.param_11))) != 0) || ((b((11.0) <= (f.param_12))) != 0))) != 0) || ((b(((b(((b((13.0) <= (f.param_11))) != 0) && ((b((DAT_0012ceb0) <= (f.dVar39))) != 0))) != 0) || ((b(((b((9.0) <= (f.fVar54))) != 0) || ((b(((b((readI32(f.param_1.plus(0x210))) != (0))) != 0) || ((b(!((f.bVar12) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) 4499 else 4498
        }
        4501 -> {
            if ((b(((b((2.3) < (f.dVar31))) != 0) && ((b(((b(((b((f.dVar39) < (DAT_0012ceb0))) != 0) || ((b((DAT_0012cdc8) < (((f.fVar40) + (f.param_12))))) != 0))) != 0) || ((b((f.dVar62) < (5.3))) != 0))) != 0))) != 0) 4500 else 34
        }
        4502 -> {
            42
        }
        4503 -> {
            writeI32(f.param_1.plus(0x208), readI32(f.param_1.plus(0x20c)))
            4502
        }
        4504 -> {
            if ((b(((b(((b(((b((5.5) < (f.fVar55))) != 0) && ((b((f.param_12) < (10.5))) != 0))) != 0) && ((b((f.fVar23) < (8.0))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x1d4))) < (6.8))) != 0) && ((f.bVar12) != 0))) != 0))) != 0) 4503 else 4501
        }
        4505 -> {
            42
        }
        4506 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4505
        }
        4507 -> {
            f.dVar39 = kotlin.math.exp(((((f.dVar39) * (DAT_0012cea0))) * (f.fVar22)))
            4506
        }
        4508 -> {
            f.dVar39 = ((f.dVar53) + (-(11.5)))
            26
        }
        4509 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4508
        }
        4510 -> {
            42
        }
        4511 -> {
            writeI32(f.param_1.plus(0x208), readI32(f.param_1.plus(0x20c)))
            4510
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep141(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4512 -> {
            if ((b((f.param_10) <= (10.0))) != 0) 4511 else 4509
        }
        4513 -> {
            f.dVar39 = ((f.param_10) + (-(12.0)))
            26
        }
        4514 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4513
        }
        4515 -> {
            if ((b((f.param_10) <= (11.0))) != 0) 4512 else 4514
        }
        4516 -> {
            25
        }
        4517 -> {
            f.dVar39 = ((f.param_10) + (-(12.0)))
            4516
        }
        4518 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4517
        }
        4519 -> {
            if ((b((12.0) < (f.param_10))) != 0) 4518 else 4515
        }
        4520 -> {
            25
        }
        4521 -> {
            f.dVar39 = ((f.dVar53) + (DAT_0012cea8))
            4520
        }
        4522 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4521
        }
        4523 -> {
            if ((b((13.0) < (f.param_10))) != 0) 4522 else 4519
        }
        4524 -> {
            42
        }
        4525 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4524
        }
        4526 -> {
            f.dVar39 = kotlin.math.exp(((((f.dVar39) * (DAT_0012cea0))) * (f.fVar22)))
            4525
        }
        4527 -> {
            f.dVar39 = ((f.dVar53) + (-(13.5)))
            25
        }
        4528 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4527
        }
        4529 -> {
            if ((b((14.0) < (f.param_10))) != 0) 4528 else 4523
        }
        4530 -> {
            42
        }
        4531 -> {
            if ((b((15.0) < (f.param_10))) != 0) 4530 else 4529
        }
        4532 -> {
            if ((b(((b((4.0) < (f.fVar22))) != 0) && ((b(((b(((b((f.param_11) < (13.2))) != 0) && ((b((0.5) < (((f.fVar40) + (f.param_12))))) != 0))) != 0) && ((f.bVar12) != 0))) != 0))) != 0) 4531 else 4504
        }
        4533 -> {
            24
        }
        4534 -> {
            if ((b(((b(((b((5.6) < (f.dVar62))) != 0) && ((b((f.fVar23) < (8.2))) != 0))) != 0) && ((f.bVar12) != 0))) != 0) 4533 else 4532
        }
        4535 -> {
            f.fVar23 = f32(readF32(f.param_1.plus(0x230)))
            4534
        }
        4536 -> {
            f.bVar12 = b((b((f.iVar15) == (0))) != 0)
            4535
        }
        4537 -> {
            42
        }
        4538 -> {
            writeI32(f.param_1.plus(0x208), readI32(f.param_1.plus(0x20c)))
            4537
        }
        4539 -> {
            if ((b((f.iVar19) == (0))) != 0) 4538 else 4537
        }
        4540 -> {
            if ((b(((b(((b((f.fVar22) < (1.5))) != 0) && ((b((readF32(f.param_1.plus(0x1d8))) < (7.0))) != 0))) != 0) && ((b((f.iVar15) == (0))) != 0))) != 0) 24 else 4536
        }
        4541 -> {
            42
        }
        4542 -> {
            f.iVar16 = 0
            4541
        }
        4543 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4542
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep142(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4544 -> {
            f.dVar39 = kotlin.math.exp(((((f.dVar39) * (DAT_0012cea0))) * (f.fVar22)))
            4543
        }
        4545 -> {
            f.dVar39 = ((f.dVar53) + (-(14.5)))
            4544
        }
        4546 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4545
        }
        4547 -> {
            23
        }
        4548 -> {
            f.fVar40 = f32(((f.param_10) + (-(14.0))))
            4547
        }
        4549 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4548
        }
        4550 -> {
            42
        }
        4551 -> {
            f.iVar16 = 0
            4550
        }
        4552 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4551
        }
        4553 -> {
            f.dVar39 = kotlin.math.exp(((((f.dVar39) * (DAT_0012cea0))) * (f.fVar22)))
            4552
        }
        4554 -> {
            f.dVar39 = ((f.dVar53) + (f.dVar39))
            22
        }
        4555 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4554
        }
        4556 -> {
            f.dVar39 = DAT_0012ced8
            4555
        }
        4557 -> {
            if ((b((13.5) < (f.param_10))) != 0) 4556 else 4555
        }
        4558 -> {
            f.dVar39 = DAT_0012cea8
            4557
        }
        4559 -> {
            if ((b((f.param_10) <= (14.0))) != 0) 4558 else 4549
        }
        4560 -> {
            if ((b((f.param_10) <= (14.5))) != 0) 4559 else 4546
        }
        4561 -> {
            f.dVar39 = f.fVar40
            4544
        }
        4562 -> {
            f.fVar40 = f32(((f.param_10) + (-(15.0))))
            23
        }
        4563 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4562
        }
        4564 -> {
            if ((b((f.param_10) <= (15.0))) != 0) 4560 else 4563
        }
        4565 -> {
            42
        }
        4566 -> {
            f.iVar16 = 0
            4565
        }
        4567 -> {
            writeI32(f.param_1.plus(0x208), readI32(f.param_1.plus(0x20c)))
            4566
        }
        4568 -> {
            if ((b(((b(((b((readF32(f.param_1.plus(0x248))) < (0.3))) != 0) && ((b((((readF32(f.param_1.plus(0x24c))) + (readF32(f.param_1.plus(0x248))))) < (0.0))) != 0))) != 0) && ((b(((b(((b((-(0.35)) < (f.dVar42))) != 0) && ((b((readF32(f.param_1.plus(0x1d8))) < (7.3))) != 0))) != 0) || ((b(((b((-(0.35)) < (f.dVar42))) != 0) && ((b((readF32(f.param_1.plus(0x1d8))) < (7.3))) != 0))) != 0))) != 0))) != 0) 4567 else 4564
        }
        4569 -> {
            20
        }
        4570 -> {
            if ((b(((b((f.param_14) < (0x360))) != 0) && ((b((f.iVar19) == (1))) != 0))) != 0) 4569 else 4568
        }
        4571 -> {
            if ((b(((b(((b(((b(((b((0x240) < (f.param_14))) != 0) && ((b((14.0) < (f.param_11))) != 0))) != 0) && ((b(((b((13.0) < (f.param_10))) != 0) && ((b(((b((f.dVar31) < (2.3))) != 0) && ((b((f.iVar15) == (0))) != 0))) != 0))) != 0))) != 0) && ((b((1.5) < (f.fVar22))) != 0))) != 0) && ((b(((b(((b((f.param_10) < (14.0))) != 0) && ((b((1.2) < (f.dVar31))) != 0))) != 0) && ((b((f.iVar21) == (0))) != 0))) != 0))) != 0) 4570 else 4540
        }
        4572 -> {
            f.dVar31 = f.fVar22
            4571
        }
        4573 -> {
            42
        }
        4574 -> {
            f.iVar16 = 0
            4573
        }
        4575 -> {
            22
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep143(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4576 -> {
            f.dVar39 = ((f.param_10) + (-(15.0)))
            4575
        }
        4577 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4576
        }
        4578 -> {
            f.dVar39 = ((f.dVar53) + (-(14.5)))
            4575
        }
        4579 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4578
        }
        4580 -> {
            42
        }
        4581 -> {
            f.iVar16 = 0
            4580
        }
        4582 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.dVar39) * (f.fVar22)))))
            4581
        }
        4583 -> {
            f.dVar39 = kotlin.math.exp(((((f.dVar39) * (DAT_0012cea0))) * (f.fVar22)))
            4582
        }
        4584 -> {
            f.dVar39 = ((f.dVar53) + (f.dVar39))
            4583
        }
        4585 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4584
        }
        4586 -> {
            f.dVar39 = DAT_0012cee8
            4585
        }
        4587 -> {
            if ((b(((b(((b((f.param_10) <= (13.5))) != 0) && ((run { run { f.dVar39 = DAT_0012cea8; DAT_0012cea8 }; b((f.param_10) <= (13.0)) }) != 0))) != 0) && ((run { run { f.dVar39 = DAT_0012cee0; DAT_0012cee0 }; b((12.5) < (f.param_10)) }) != 0))) != 0) 4586 else 4585
        }
        4588 -> {
            f.dVar39 = DAT_0012cef0
            4587
        }
        4589 -> {
            f.dVar39 = ((f.param_10) + (-(14.0)))
            4583
        }
        4590 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x20c)))
            4589
        }
        4591 -> {
            if ((b((f.param_10) <= (14.0))) != 0) 4588 else 4590
        }
        4592 -> {
            if ((b((f.param_10) <= (14.5))) != 0) 4591 else 4579
        }
        4593 -> {
            if ((b((15.0) < (f.param_10))) != 0) 4577 else 4592
        }
        4594 -> {
            if ((b((f.iVar19) != (1))) != 0) 4593 else 20
        }
        4595 -> {
            42
        }
        4596 -> {
            writeF32(f.param_1.plus(0x208), f32(readF32(f.param_1.plus(0x20c))))
            4595
        }
        4597 -> {
            if ((b((readF32(f.param_1.plus(0x20c))) <= (readF32(f.param_1.plus(0x208))))) != 0) 4596 else 4595
        }
        4598 -> {
            f.iVar16 = 0
            4597
        }
        4599 -> {
            if ((b(((b((readF32(f.param_1.plus(0x274))) < (3.5))) != 0) && ((b((48.0) < (readF32(f.param_1.plus(0x18c))))) != 0))) != 0) 4598 else 4594
        }
        4600 -> {
            42
        }
        4601 -> {
            writeF32(f.param_1.plus(0x208), f32(readF32(f.param_1.plus(0x20c))))
            4600
        }
        4602 -> {
            if ((b((readF32(f.param_1.plus(0x20c))) <= (readF32(f.param_1.plus(0x208))))) != 0) 4601 else 4600
        }
        4603 -> {
            f.iVar16 = 0
            4602
        }
        4604 -> {
            if ((b((readF32(f.param_1.plus(0x274))) < (2.8))) != 0) 4603 else 4599
        }
        4605 -> {
            21
        }
        4606 -> {
            if ((b(((b((DAT_0012cc98) <= (((f.fVar40) + (f.param_12))))) != 0) || ((b((f.iVar21) != (0))) != 0))) != 0) 4605 else 4604
        }
        4607 -> {
            21
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep144(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4608 -> {
            if ((b((f.param_14) < (0x241))) != 0) 4607 else 19
        }
        4609 -> {
            21
        }
        4610 -> {
            19
        }
        4611 -> {
            if ((b(((b((0x240) < (f.param_14))) != 0) && ((b((1.0) < (((f.fVar55) - (readF32(f.param_1.plus(0x170))))))) != 0))) != 0) 4610 else 4609
        }
        4612 -> {
            if ((b((f.iVar19) != (0))) != 0) 4611 else 4608
        }
        4613 -> {
            if ((b(((b(((b(((b((f.iVar15) == (0))) != 0) && ((b((13.1) < (f.param_11))) != 0))) != 0) && ((b((12.0) < (f.param_10))) != 0))) != 0) && ((b((f.fVar22) < (2.5))) != 0))) != 0) 4612 else 21
        }
        4614 -> {
            f.fVar40 = f32(((f.fVar57) - (f.param_10)))
            4613
        }
        4615 -> {
            f.iVar15 = readI32(f.param_1.plus(0x174))
            4614
        }
        4616 -> {
            8
        }
        4617 -> {
            42
        }
        4618 -> {
            if ((b((readI32(f.param_1.plus(0x210))) < (2))) != 0) 4617 else 4616
        }
        4619 -> {
            if ((b(((b((13.0) < (f.param_12))) != 0) && ((b(((b((f.fVar57) < (0.6))) != 0) || ((b((f.fVar35) < (0.6))) != 0))) != 0))) != 0) 4618 else 4615
        }
        4620 -> {
            42
        }
        4621 -> {
            if ((b(((b(((b(((b((f.dVar62) < (DAT_0012ce60))) != 0) && ((run { run { f.fVar40 = f32(readF32(f.param_1.plus(0x170))); f32(readF32(f.param_1.plus(0x170))) }; b(((b((f.fVar40) < (3.5))) != 0) && ((b((1.2) < (((f.fVar55) - (f.fVar40))))) != 0)) }) != 0))) != 0) && ((b((3.0) < (f.fVar40))) != 0))) != 0) && ((b((6.5) < (readF32(f.param_1.plus(0x230))))) != 0))) != 0) 4620 else 4619
        }
        4622 -> {
            f.iVar16 = f.iVar21
            4621
        }
        4623 -> {
            f.dVar62 = f.fVar55
            4622
        }
        4624 -> {
            7
        }
        4625 -> {
            if ((b((f.dVar42) <= (DAT_0012ce98))) != 0) 4624 else 4623
        }
        4626 -> {
            f.dVar42 = readF32(f.param_1.plus(0x24c))
            4625
        }
        4627 -> {
            7
        }
        4628 -> {
            if ((b(((b(((b((DAT_0012ce90) <= (f.dVar39))) != 0) && ((b((9.0) <= (f.fVar54))) != 0))) != 0) || ((b((9.5) <= (f.fVar55))) != 0))) != 0) 4627 else 4626
        }
        4629 -> {
            f.dVar39 = f.param_12
            4628
        }
        4630 -> {
            f.iVar21 = 1
            18
        }
        4631 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((f.fVar40) * (f.dVar39)))))
            4630
        }
        4632 -> {
            f.dVar39 = DAT_0012ce80
            17
        }
        4633 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x20c)))
            4632
        }
        4634 -> {
            if ((b((readI32(f.param_1.plus(0x174))) == (0))) != 0) 4633 else 4630
        }
        4635 -> {
            17
        }
        4636 -> {
            f.dVar39 = 0.95
            4635
        }
        4637 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x20c)))
            4636
        }
        4638 -> {
            if ((b((readI32(f.param_1.plus(0x174))) == (0))) != 0) 4637 else 4630
        }
        4639 -> {
            18
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep145(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4640 -> {
            if ((b((f.iVar21) != (1))) != 0) 4639 else 4638
        }
        4641 -> {
            17
        }
        4642 -> {
            f.dVar39 = DAT_0012ce78
            4641
        }
        4643 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x20c)))
            4642
        }
        4644 -> {
            if ((b((readI32(f.param_1.plus(0x174))) == (0))) != 0) 4643 else 4630
        }
        4645 -> {
            6
        }
        4646 -> {
            if ((b(((b((f.param_14) < (0xea1))) != 0) || ((b((f.iVar21) != (1))) != 0))) != 0) 4645 else 4644
        }
        4647 -> {
            if ((b(uLt(((f.param_14) - (0xd81)), 0x11f))) != 0) 4640 else 4646
        }
        4648 -> {
            if ((b(((b(uLt(((f.param_14) - (0xc61)), 0x11f))) != 0) && ((b((f.iVar21) == (1))) != 0))) != 0) 4634 else 4647
        }
        4649 -> {
            f.iVar21 = readI32(f.param_1.plus(0x254))
            4648
        }
        4650 -> {
            writeI32(f.param_1.plus(0x1fc), 1)
            4649
        }
        4651 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(f.dVar39)))
            4650
        }
        4652 -> {
            writeI32(f.param_1.plus(0x210), 2)
            4651
        }
        4653 -> {
            f.dVar39 = ((readF32(f.param_1.plus(0x20c))) * (DAT_0012ce88))
            4652
        }
        4654 -> {
            f.iVar19 = 1
            4653
        }
        4655 -> {
            if ((b(((b(((b((f.fVar35) < (0.5))) != 0) && ((b((0x360) < (f.param_14))) != 0))) != 0) && ((b(((b((108.0) < (readF32(f.param_1.plus(8))))) != 0) && ((b((readF32(f.param_1.plus(0x170))) < (3.0))) != 0))) != 0))) != 0) 4654 else 4649
        }
        4656 -> {
            writeI32(f.param_1.plus(0x208), readI32(f.param_1.plus(0x20c)))
            16
        }
        4657 -> {
            5
        }
        4658 -> {
            writeI32(f.param_1.plus(0x208), readI32(f.param_1.plus(0x20c)))
            4657
        }
        4659 -> {
            f.iVar19 = 0
            4658
        }
        4660 -> {
            16
        }
        4661 -> {
            if ((b(((b(((b(((b((f.param_11) <= (13.2))) != 0) || ((b((f.iVar19) != (0))) != 0))) != 0) || ((b((f.param_12) <= (10.5))) != 0))) != 0) || ((b((0x35f) < (f.param_14))) != 0))) != 0) 4660 else 4659
        }
        4662 -> {
            if ((b(((b(((b((f.param_14) < (0x361))).or((f.bVar12).xor(1))) != 0)) != 0) || ((b((readI32(f.param_1.plus(0x174))) != (0))) != 0))) != 0) 4661 else 15
        }
        4663 -> {
            writeF32(f.param_1.plus(0x208), f32(f32(((readF32(f.param_1.plus(0x20c))) * (DAT_0012ce80)))))
            16
        }
        4664 -> {
            15
        }
        4665 -> {
            if ((b(((b((9.0) < (readF32(f.param_1.plus(0x1d8))))) != 0) && ((b((9.0) < (readF32(f.param_1.plus(0x1d4))))) != 0))) != 0) 4664 else 4663
        }
        4666 -> {
            4
        }
        4667 -> {
            f.dVar39 = 0.95
            4666
        }
        4668 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x20c)))
            4667
        }
        4669 -> {
            if ((b((f.param_14) < (0x241))) != 0) 4668 else 4665
        }
        4670 -> {
            if ((b(((b((0x360) < (f.param_14))) != 0) || ((b(((f.bVar12).xor(1)) != 0)) != 0))) != 0) 4662 else 4669
        }
        4671 -> {
            f.bVar10 = b((b((0x360) < (f.param_14))) != 0)
            4670
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep146(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4672 -> {
            f.bVar12 = b((b((f.iVar19) == (1))) != 0)
            14
        }
        4673 -> {
            f.bVar7 = b((0) != 0)
            4672
        }
        4674 -> {
            f.iVar19 = readI32(f.param_1.plus(0x1fc))
            4673
        }
        4675 -> {
            writeI32(f.param_1.plus(0x1fc), 0)
            13
        }
        4676 -> {
            3
        }
        4677 -> {
            writeI32(f.param_1.plus(0x1fc), 1)
            4676
        }
        4678 -> {
            if ((b(((b(((b(((b(((b((f.param_14) < (0x241))) != 0) || ((b((readF32(f.param_1.plus(0x1d8))) <= (9.0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1d4))) <= (9.0))) != 0))) != 0) || ((b(((b((((readF32(f.param_1.plus(0x13c))) - (readF32(f.param_1.plus(0x170))))) <= (2.0))) != 0) || ((b((3.9) <= (readF32(f.param_1.plus(0x170))))) != 0))) != 0))) != 0) || ((b((48.0) <= (readF32(f.param_1.plus(0x18c))))) != 0))) != 0) 11 else 12
        }
        4679 -> {
            0
        }
        4680 -> {
            if ((b(((b((5.0) <= (f.fVar55))) != 0) || ((b((f.fVar55) <= (0.0))) != 0))) != 0) 4679 else 10
        }
        4681 -> {
            f.bVar7 = b((1) != 0)
            4680
        }
        4682 -> {
            f.fVar55 = f32(readF32(f.param_1.plus(0x234)))
            4681
        }
        4683 -> {
            f.bVar8 = b((1) != 0)
            9
        }
        4684 -> {
            f.bVar9 = b((0) != 0)
            4683
        }
        4685 -> {
            f.bVar11 = b((b(uLt(((f.param_14) - (0x121)), 0x11f))) != 0)
            4684
        }
        4686 -> {
            writeI32(f.param_1.plus(0x254), 1)
            4685
        }
        4687 -> {
            if ((b(((b((readF32(f.param_1.plus(0x234))) < (5.0))) != 0) || ((b((0.5) < (((((((readF32(f.param_1.plus(0x230))) - (f.fVar54))) - (f.fVar54))) - (readF32(f.param_1.plus(0x234))))))) != 0))) != 0) 4686 else 4685
        }
        4688 -> {
            if ((b((f.param_14) < (0xc61))) != 0) 4338 else 4687
        }
        4689 -> {
            writeF32(f.param_1.plus(0x194), f32(f.param_4))
            4688
        }
        4690 -> {
            f.fVar35 = f32(((f.param_10) - (f.param_12)))
            4689
        }
        4691 -> {
            f.dVar53 = f.param_10
            4690
        }
        4692 -> {
            f.fVar22 = f32(((f.param_11) - (f.param_12)))
            4691
        }
        4693 -> {
            f.fVar57 = f32(((f.param_11) - (f.param_10)))
            4692
        }
        4694 -> {
            writeI32(f.param_1.plus(0x198), 0)
            4693
        }
        4695 -> {
            writeF32(f.param_1.plus(0x19c), f32(f.param_4))
            4694
        }
        4696 -> {
            writeF32(f.param_1.plus(0x1a0), f32(f.fVar22))
            4695
        }
        4697 -> {
            if ((b(((b((6.0) < (((f.fVar22) - (f.fVar35))))) != 0) && ((run { run { f.fVar22 = f32(((((readF32(f.param_1.plus(0x19c))) - (f.param_4))) / (f32((readI32(f.param_1.plus(0x198))).toDouble())))); f32(((((readF32(f.param_1.plus(0x19c))) - (f.param_4))) / (f32((readI32(f.param_1.plus(0x198))).toDouble())))) }; b((readF32(f.param_1.plus(0x1a0))) < (f.fVar22)) }) != 0))) != 0) 4696 else 4695
        }
        4698 -> {
            f.fVar35 = f32(readF32(f.param_1.plus(0x134)))
            4697
        }
        4699 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x144)))
            4698
        }
        4700 -> {
            f.fVar35 = f32(readF32(f.param_1.plus(0x154)))
            4697
        }
        4701 -> {
            f.fVar22 = f32(readF32(f.param_1.plus(0x150)))
            4700
        }
        4702 -> {
            if ((b((f.param_14) < (0x121))) != 0) 4699 else 4701
        }
        4703 -> {
            if ((b(((b((f.dVar38) < (DAT_0012cde0))) != 0) && ((b(((b((0.3) < (f.dVar38))) != 0) && ((b((4.5) < (((readF32(f.param_1.plus(0x19c))) - (f.param_4))))) != 0))) != 0))) != 0) 4702 else 4695
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep147(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4704 -> {
            writeI32(f.param_1.plus(0x198), ((readI32(f.param_1.plus(0x198))) + (1)))
            4693
        }
        4705 -> {
            if ((b(((b((f.param_14) < (0x1f))) != 0) || ((b((0.0) <= (((f.param_4) - (readF32(f.param_1.plus(0x194))))))) != 0))) != 0) 4703 else 4704
        }
        4706 -> {
            writeF32(f.param_1.plus(0x1a8), f32(f.fVar54))
            4705
        }
        4707 -> {
            writeF32(f.param_1.plus(0x1a4), f32(((readF32(f.param_1.plus(0x1a4))) + (f.param_4))))
            4706
        }
        4708 -> {
            f.fVar54 = f32(((((readF32(f.param_1.plus(0x1a4))) + (f.param_4))) / (f32((((f.param_14) + (1))).toDouble()))))
            4707
        }
        4709 -> {
            f.dVar38 = f.param_4
            4708
        }
        else -> error("bad C state: $pc")
    }
}

