@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a

internal fun ClippingfilterStep120(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3840 -> {
            writeI32(f.pjVar4, 2)
            3839
        }
        3841 -> {
            if ((b(((b(((b(((b((f.param_14) < (0x5a1))) != 0) || ((b((1.5) <= (f.fVar37))) != 0))) != 0) || ((b((1.5) <= (readF32(f.param_1.plus(0x28))))) != 0))) != 0) || ((b((readF32(f.pjVar2)) < (readF32(f.pjVar3)))) != 0))) != 0) 3810 else 3840
        }
        3842 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (f.dVar30)))))
            3841
        }
        3843 -> {
            writeI32(f.pjVar4, 2)
            3842
        }
        3844 -> {
            f.iVar21 = 2
            3843
        }
        3845 -> {
            if ((b(((b(((b(((b(((b((13.0) < (f.fVar72))) != 0) && ((b((8.5) < (readF32(f.param_1.plus(0x1fc))))) != 0))) != 0) && ((b((8.5) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) && ((b(((b(((b((f.dVar29) < (DAT_0012f1d0))) != 0) && ((b((f.fVar71) < (3.0))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x1b0))) < (48.0))) != 0) && ((b(((b((f.iVar20) == (0))) != 0) && ((b((readF32(f.param_1.plus(0x254))) < (10.5))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b((48.0) < (readF32(f.param_1.plus(0x2c))))) != 0) && ((b(((b((readF32(f.param_1.plus(0x298))) < (2.5))) != 0) && ((b((readF32(f.pjVar3)) <= (readF32(f.pjVar2)))) != 0))) != 0))) != 0))) != 0) 3844 else 3841
        }
        3846 -> {
            f.dVar30 = DAT_0012ee70
            3845
        }
        3847 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (DAT_0012ee70)))))
            3846
        }
        3848 -> {
            f.iVar21 = 2
            3847
        }
        3849 -> {
            if ((b((f.iVar20) == (0))) != 0) 3848 else 3846
        }
        3850 -> {
            writeI32(f.pjVar4, 2)
            3849
        }
        3851 -> {
            f.iVar21 = 2
            3850
        }
        3852 -> {
            if ((b(((b(((b(((b(((b((11.0) < (f.fVar72))) != 0) && ((b((8.0) < (readF32(f.param_1.plus(0x1fc))))) != 0))) != 0) && ((b((8.0) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) && ((b(((b(((b((f.fVar80) < (5.0))) != 0) && ((b((f.dVar75) < (DAT_0012f068))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x1b0))) < (48.0))) != 0) && ((b(((b((f.fVar37) < (DAT_0012f070))) != 0) && ((b((readF32(f.param_1.plus(0x28))) < (DAT_0012f070))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x188))) < (DAT_0012f070))) != 0) && ((b((readF32(f.pjVar3)) <= (readF32(f.pjVar2)))) != 0))) != 0))) != 0) 3851 else 3846
        }
        3853 -> {
            f.fVar72 = f32(readF32(f.param_1.plus(0x174)))
            3852
        }
        3854 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (f.dVar30)))))
            3853
        }
        3855 -> {
            writeI32(f.pjVar4, 2)
            3854
        }
        3856 -> {
            f.iVar21 = 2
            3855
        }
        3857 -> {
            if ((b(((b(((b(((b(((b(((b((f.dVar51) < (1.2))) != 0) && ((b((f.fVar80) < (5.0))) != 0))) != 0) && ((b((f32((readF32(f.param_1.plus(0x254))) - (f.fVar80))) < (2.5))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x298))) < (2.0))) != 0) && ((b((readF32(f.param_1.plus(0x1b0))) < (60.0))) != 0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x1fc))) < (6.5))) != 0))) != 0) && ((b(((b((f.iVar20) == (0))) != 0) && ((b((readF32(f.pjVar3)) <= (readF32(f.pjVar2)))) != 0))) != 0))) != 0) 3856 else 3853
        }
        3858 -> {
            f.dVar51 = f.fVar61
            3857
        }
        3859 -> {
            f.dVar30 = DAT_0012ee70
            3858
        }
        3860 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (DAT_0012ee70)))))
            3859
        }
        3861 -> {
            writeI32(f.pjVar4, 2)
            3860
        }
        3862 -> {
            f.iVar21 = 2
            3861
        }
        3863 -> {
            writeI32(f.pjVar4, 1)
            3859
        }
        3864 -> {
            f.iVar21 = 1
            3863
        }
        3865 -> {
            if ((b(((b((48.0) <= (readF32(f.param_1.plus(0x2c))))) != 0) || ((b(((b((54.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0) && ((b((f.dVar75) <= (3.9))) != 0))) != 0))) != 0) 3862 else 3864
        }
        3866 -> {
            if ((b(((b(((b(((b((f.fVar61) < (1.0))) != 0) && ((b((5.0) < (f.fVar80))) != 0))) != 0) && ((b((f32((readF32(f.param_1.plus(0x254))) - (f.fVar80))) < (DAT_0012f070))) != 0))) != 0) && ((b(((b(((b((readF32(f.param_1.plus(0x298))) < (4.0))) != 0) && ((b((readF32(f.param_1.plus(0x1b0))) < (66.0))) != 0))) != 0) && ((b(((b((f.iVar20) == (0))) != 0) && ((b((10.0) < (readF32(f.param_1.plus(0x174))))) != 0))) != 0))) != 0))) != 0) 3865 else 3859
        }
        3867 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (DAT_0012ee70)))))
            3866
        }
        3868 -> {
            f.iVar21 = 2
            3867
        }
        3869 -> {
            if ((b(((b((readF32(f.param_1.plus(0x1b0))) <= (48.0))) != 0) || ((b((f.dVar38) <= (1.2))) != 0))) != 0) 3868 else 3866
        }
        3870 -> {
            writeI32(f.pjVar4, 2)
            3869
        }
        3871 -> {
            f.iVar21 = 2
            3870
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep121(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3872 -> {
            if ((b(((b(((b(((b((5.5) < (f.fVar80))) != 0) && ((b((f.fVar61) < (1.5))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x298))) < (DAT_0012f030))) != 0))) != 0) && ((b(((b(((b((54.0) < (readF32(f.param_1.plus(0x1b0))))) != 0) && ((b((10.0) < (readF32(f.param_1.plus(0x174))))) != 0))) != 0) && ((b(((b((((f.fVar61) + (1.0))) < (f32((readF32(f.param_1.plus(0x254))) - (f.fVar79))))) != 0) && ((b((readF32(f.param_1.plus(0x1f8))) < (DAT_0012ef68))) != 0))) != 0))) != 0))) != 0) 3871 else 3866
        }
        3873 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (DAT_0012ee70)))))
            3872
        }
        3874 -> {
            writeI32(f.pjVar4, 2)
            3873
        }
        3875 -> {
            f.iVar21 = 2
            3874
        }
        3876 -> {
            if ((b(((b(((b((f.fVar61) < (1.0))) != 0) && ((b((readF32(f.param_1.plus(0x298))) < (DAT_0012f070))) != 0))) != 0) && ((b(((b(((b(((b((readF32(f.param_1.plus(0x2c))) < (48.0))) != 0) && ((b(((b((60.0) < (readF32(f.param_1.plus(0x1b0))))) != 0) && ((b((5.3) < (f.dVar29))) != 0))) != 0))) != 0) && ((b((f.fVar71) < (3.0))) != 0))) != 0) && ((b((f.iVar20) == (0))) != 0))) != 0))) != 0) 3875 else 3872
        }
        3877 -> {
            f.dVar29 = f.fVar80
            3876
        }
        3878 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (DAT_0012ee70)))))
            3877
        }
        3879 -> {
            f.iVar21 = 2
            3878
        }
        3880 -> {
            if ((b((f.iVar20) == (0))) != 0) 3879 else 3877
        }
        3881 -> {
            writeI32(f.pjVar4, 2)
            3880
        }
        3882 -> {
            f.iVar21 = 2
            3881
        }
        3883 -> {
            if ((b(((b(((b((f.fVar61) < (2.0))) != 0) && ((b((5.5) < (f.fVar80))) != 0))) != 0) && ((b(((b((((f.fVar61) + (1.0))) < (f32((readF32(f.param_1.plus(0x254))) - (f.fVar79))))) != 0) && ((b(((b(((b(((b((readF32(f.param_1.plus(0x298))) < (3.3))) != 0) && ((b((readF32(f.param_1.plus(0x1b0))) < (54.0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x1fc))) < (9.0))) != 0))) != 0) && ((b((f.dVar38) <= (DAT_0012ee88))) != 0))) != 0))) != 0))) != 0) 3882 else 3877
        }
        3884 -> {
            f.fVar61 = f32(f32((f.fVar79) - (f.fVar80)))
            3883
        }
        3885 -> {
            f.fVar80 = f32(readF32(f.param_1.plus(600)))
            3884
        }
        3886 -> {
            f.iVar21 = 1
            119
        }
        3887 -> {
            118
        }
        3888 -> {
            f.iVar21 = 1
            3887
        }
        3889 -> {
            117
        }
        3890 -> {
            if ((b(((b((f.iVar20) != (1))) != 0) && ((b(((b(((b(((b(((b((readF32(f.param_1.plus(0x1fc))) < (9.0))) != 0) && ((b((f32((readF32(f.param_1.plus(0x1fc))) - (readF32(f.param_1.plus(0x1f8))))) < (1.5))) != 0))) != 0) && ((b((readF32(f.param_1.plus(600))) < (9.0))) != 0))) != 0) && ((b(((b((DAT_0012f1b0) <= (readF32(f.param_1.plus(0x270))))) != 0) || ((b((DAT_0012f1c0) <= (((readF32(f.param_1.plus(0x26c))) - (kotlin.math.abs(readF32(f.param_1.plus(0x270)))))))) != 0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(600))) <= (5.8))) != 0))) != 0))) != 0) 3889 else 3888
        }
        3891 -> {
            if ((b(((b(((b((DAT_0012eef8) < (f32((f.fVar71) - (readF32(f.param_1.plus(0x28))))))) != 0) && ((b((60.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x1f8))) < (8.0))) != 0) && ((b(((b((DAT_0012f030) < (readF32(f.param_1.plus(0x178))))) != 0) && ((b((DAT_0012eef8) < (f32((readF32(f.param_1.plus(0x188))) - (readF32(f.param_1.plus(0x28))))))) != 0))) != 0))) != 0))) != 0) 3890 else 3886
        }
        3892 -> {
            if ((b(((b(((b((0) < (f.iVar19))) != 0) && ((b((0x240) < (((f.param_14) - (f.iVar19))))) != 0))) != 0) && ((b((f.fVar34) < (f.fVar67))) != 0))) != 0) 3891 else 119
        }
        3893 -> {
            f.iVar21 = 1
            3892
        }
        3894 -> {
            writeI32(f.pjVar4, 1)
            114
        }
        3895 -> {
            117
        }
        3896 -> {
            if ((b(((b(((b((DAT_0012f188) < (f.dVar30))) != 0) || ((b((f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))) < (0.3))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(600))) < (DAT_0012f1d0))) != 0) && ((b(((b((f.fVar72) <= (9.0))) != 0) || ((b((readF32(f.param_1.plus(0x1fc))) <= (9.0))) != 0))) != 0))) != 0))) != 0) 3895 else 113
        }
        3897 -> {
            118
        }
        3898 -> {
            writeF32(f.pjVar2, f32(f32(((readF32(f.pjVar3)) * (DAT_0012ee70)))))
            3897
        }
        3899 -> {
            f.iVar21 = 2
            3898
        }
        3900 -> {
            117
        }
        3901 -> {
            if ((b(((b(((b((4.3) < (f.dVar29))) != 0) && ((b((readF32(f.param_1.plus(0x254))) < (6.5))) != 0))) != 0) || ((b((f32((f32((readF32(f.param_1.plus(0x254))) - (f32((f.fVar79) + (f.fVar79))))) - (f.fVar61))) < (DAT_0012f010))) != 0))) != 0) 3900 else 3899
        }
        3902 -> {
            113
        }
        3903 -> {
            if ((b(((b(((b(((b((f.dVar36) < (DAT_0012f028))) != 0) || ((b(((b(((b((f.dVar51) < (DAT_0012f238))) != 0) && ((b((f.dVar30) < (DAT_0012f240))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x174))) < (9.5))) != 0))) != 0))) != 0) || ((b(((b(((b((DAT_0012ee80) < (f.dVar38))) != 0) && ((b((DAT_0012f030) < (f.dVar75))) != 0))) != 0) && ((b((f.dVar75) < (DAT_0012f048))) != 0))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x1b0))) < (60.0))) != 0) && ((b(((b(((b((3.9) < (f.dVar75))) != 0) && ((b((DAT_0012f150) < (f.dVar29))) != 0))) != 0) || ((b(((b((3.0) < (f.fVar71))) != 0) && ((b((f.dVar75) < (3.9))) != 0))) != 0))) != 0))) != 0))) != 0) 3902 else 3901
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep122(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3904 -> {
            113
        }
        3905 -> {
            100
        }
        3906 -> {
            if ((b(((b((f.fVar61) <= (6.0))) != 0) && ((b((8.0) <= (readF32(f.param_1.plus(0x174))))) != 0))) != 0) 3905 else 3904
        }
        3907 -> {
            109
        }
        3908 -> {
            if ((b(((b((DAT_0012f230) <= (f.dVar51))) != 0) || ((b((f.dVar36) <= (DAT_0012f1c0))) != 0))) != 0) 3907 else 3906
        }
        3909 -> {
            if ((b(((b(((b((0.3) <= (f.dVar51))) != 0) && ((b((f.dVar36) <= (DAT_0012f1c0))) != 0))) != 0) || ((b((6.0) <= (f.fVar61))) != 0))) != 0) 3908 else 3904
        }
        3910 -> {
            if ((b(((b(((b((f.dVar38) <= (DAT_0012ef60))) != 0) || ((b((5.8) <= (f.dVar29))) != 0))) != 0) || ((b((84.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) 3909 else 3903
        }
        3911 -> {
            113
        }
        3912 -> {
            if ((b(((b((f.dVar36) < (DAT_0012f228))) != 0) && ((b(((b(((b((DAT_0012f1b8) < (f.dVar51))) != 0) && ((b((6.5) < (f.fVar72))) != 0))) != 0) && ((b((f.fVar61) < (4.5))) != 0))) != 0))) != 0) 3911 else 3910
        }
        3913 -> {
            115
        }
        3914 -> {
            if ((b(((b((5.3) < (f.dVar29))) != 0) && ((b((readF32(f.param_1.plus(0x254))) < (7.5))) != 0))) != 0) 3913 else 3912
        }
        3915 -> {
            f.dVar29 = f.fVar61
            3914
        }
        3916 -> {
            f.fVar61 = f32(readF32(f.param_1.plus(600)))
            3915
        }
        3917 -> {
            114
        }
        3918 -> {
            f.iVar19 = readI32(f.param_1.plus(0x24c))
            3917
        }
        3919 -> {
            119
        }
        3920 -> {
            if ((b((f.iVar21) != (1))) != 0) 3919 else 3918
        }
        3921 -> {
            113
        }
        3922 -> {
            if ((b((DAT_0012f1b0) < (f.dVar30))) != 0) 3921 else 109
        }
        3923 -> {
            f.fVar42 = f32(f.param_12)
            3922
        }
        3924 -> {
            109
        }
        3925 -> {
            if ((b((DAT_0012f200) <= (f.dVar51))) != 0) 3924 else 108
        }
        3926 -> {
            f.fVar42 = f32(f.param_12)
            3925
        }
        3927 -> {
            112
        }
        3928 -> {
            writeI32(f.pjVar4, 1)
            3927
        }
        3929 -> {
            103
        }
        3930 -> {
            writeI32(f.pjVar4, 2)
            3929
        }
        3931 -> {
            writeF32(f.pjVar2, f32(f32(((f.fVar61) * (f.dVar29)))))
            3930
        }
        3932 -> {
            f.dVar29 = DAT_0012ee70
            3931
        }
        3933 -> {
            f.fVar61 = f32(readF32(f.pjVar3))
            3932
        }
        3934 -> {
            102
        }
        3935 -> {
            if ((b(((b(((b((3.5) <= (f.fVar32))) != 0) || ((b((6.0) <= (readF32(f.param_1.plus(0x1fc))))) != 0))) != 0) || ((b((8.0) <= (readF32(f.param_1.plus(0x250))))) != 0))) != 0) 3934 else 3933
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep123(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3936 -> {
            f.dVar29 = 0.95
            3931
        }
        3937 -> {
            f.fVar61 = f32(readF32(f.pjVar3))
            3936
        }
        3938 -> {
            if ((b(((b((5.0) <= (f.fVar32))) != 0) || ((b((readF32(f.param_1.plus(0x250))) <= (10.0))) != 0))) != 0) 3935 else 3937
        }
        3939 -> {
            if ((b(((b((-(0.35)) <= (f.dVar30))) != 0) && ((b((f.fVar32) <= (6.0))) != 0))) != 0) 3938 else 3928
        }
        3940 -> {
            113
        }
        3941 -> {
            if ((b(((b((f.iVar20) == (1))) != 0) || ((b(((b(((b((DAT_0012f208) < (f.dVar28))) != 0) && ((b((8.0) < (f.fVar79))) != 0))) != 0) && ((b((f.dVar39) < (DAT_0012ef70))) != 0))) != 0))) != 0) 3940 else 3939
        }
        3942 -> {
            f.fVar42 = f32(f.param_12)
            3941
        }
        3943 -> {
            105
        }
        3944 -> {
            if ((b(((b((f.dVar39) <= (0.3))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (48.0))) != 0))) != 0) 3943 else 3942
        }
        3945 -> {
            f.bVar13 = b((1) != 0)
            3944
        }
        3946 -> {
            109
        }
        3947 -> {
            113
        }
        3948 -> {
            if ((b(((b((0x240) < (f.param_14))) != 0) && ((b(((b(((b(((b((f.fVar32) < (5.5))) != 0) && ((b((10.0) < (f.fVar48))) != 0))) != 0) && ((b((f.dVar36) < (DAT_0012ef88))) != 0))) != 0) && ((b((84.0) < (readF32(f.param_1.plus(0x2c))))) != 0))) != 0))) != 0) 3947 else 3946
        }
        3949 -> {
            100
        }
        3950 -> {
            if ((b(((b((f.dVar51) < (DAT_0012f190))) != 0) && ((b(((b(((b((DAT_0012f1f8) < (f.dVar30))) != 0) && ((b((f.fVar40) < (DAT_0012f178))) != 0))) != 0) && ((b((f.fVar32) < (6.0))) != 0))) != 0))) != 0) 3949 else 3946
        }
        3951 -> {
            113
        }
        3952 -> {
            if ((b(((b((f.dVar51) < (DAT_0012f190))) != 0) && ((b((DAT_0012f188) < (f.dVar30))) != 0))) != 0) 3951 else 3950
        }
        3953 -> {
            if ((b(((b(((b(((b((4.1) <= (f.dVar45))) != 0) || ((b((DAT_0012f080) <= (f.dVar75))) != 0))) != 0) || ((b((f.fVar46) <= (DAT_0012ee78))) != 0))) != 0) && ((b(((b(((b((readF32(f.param_1.plus(0x1b0))) <= (66.0))) != 0) || ((b((DAT_0012f048) <= (f.dVar75))) != 0))) != 0) || ((b(((b((f.fVar72) <= (7.0))) != 0) && ((b((f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))) <= (DAT_0012f040))) != 0))) != 0))) != 0))) != 0) 3952 else 3946
        }
        3954 -> {
            if ((b(((b((5.0) <= (f.fVar32))) != 0) || ((b(((b((f.param_14) < (0x241))) != 0) || ((b((f.fVar48) <= (7.0))) != 0))) != 0))) != 0) 3948 else 3953
        }
        3955 -> {
            104
        }
        3956 -> {
            111
        }
        3957 -> {
            if ((b(((b(((b(((b((84.0) < (f.fVar61))) != 0) && ((b(((b((DAT_0012ee70) < (f.fVar46))) != 0) || ((b((DAT_0012ef70) < (f32((f.fVar72) - (readF32(f.param_1.plus(0x1fc))))))) != 0))) != 0))) != 0) && ((b((f.dVar75) < (3.9))) != 0))) != 0) || ((b((0) < (f.iVar20))) != 0))) != 0) 3956 else 3955
        }
        3958 -> {
            if ((b(((b(((b(((b(((b((108.0) < (f.fVar61))) != 0) || ((b(((b((72.0) < (f.fVar61))) != 0) && ((b(((f.bVar13) != 0) || ((b((readF32(f.param_1.plus(0x1fc))) < (7.0))) != 0))) != 0))) != 0))) != 0) && ((b((7.5) < (f.fVar48))) != 0))) != 0) && ((b(((b(((b((f.fVar48) < (10.0))) != 0) && ((b((4.5) < (f.fVar32))) != 0))) != 0) && ((b((f.dVar45) < (DAT_0012f150))) != 0))) != 0))) != 0) && ((b(((b((f.fVar47) < (2.0))) != 0) && ((b((f.fVar46) < (1.5))) != 0))) != 0))) != 0) 3957 else 3954
        }
        3959 -> {
            f.fVar61 = f32(readF32(f.param_1.plus(0x2c)))
            3958
        }
        3960 -> {
            if ((b((0x240) < (f.param_14))) != 0) 3959 else 3946
        }
        3961 -> {
            f.fVar42 = f32(f.param_12)
            3960
        }
        3962 -> {
            106
        }
        3963 -> {
            if ((b(((b(((b(((b((0.3) < (f.dVar39))) != 0) && ((b((0) < (f.iVar19))) != 0))) != 0) && ((b((f.fVar32) < (4.5))) != 0))) != 0) && ((b((7.0) < (f.fVar48))) != 0))) != 0) 3962 else 107
        }
        3964 -> {
            109
        }
        3965 -> {
            108
        }
        3966 -> {
            if ((b((f.dVar51) < (DAT_0012f200))) != 0) 3965 else 3964
        }
        3967 -> {
            113
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep124(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        3968 -> {
            100
        }
        3969 -> {
            if ((b(((b(((b((f.dVar51) <= (DAT_0012f200))) != 0) && ((b((f.iVar20) == (0))) != 0))) != 0) || ((b(((b((DAT_0012f1b0) <= (f.dVar30))) != 0) && ((b((f.fVar32) < (6.0))) != 0))) != 0))) != 0) 3968 else 3967
        }
        3970 -> {
            if ((b((54.0) < (readF32(f.param_1.plus(0x1b0))))) != 0) 3969 else 3966
        }
        3971 -> {
            if ((b((4.3) <= (f.dVar45))) != 0) 3970 else 3964
        }
        3972 -> {
            f.fVar42 = f32(f.param_12)
            3971
        }
        3973 -> {
            if ((b(((b((0) < (f.iVar19))) != 0) && ((b((0.3) < (f.dVar39))) != 0))) != 0) 106 else 107
        }
        3974 -> {
            if ((b(((b((5.1) <= (f.dVar45))) != 0) || ((b((f.fVar48) <= (6.5))) != 0))) != 0) 3963 else 3973
        }
        3975 -> {
            f.bVar13 = b((1) != 0)
            105
        }
        3976 -> {
            if ((b((f.fVar42) <= (DAT_0012ee90))) != 0) 3975 else 3945
        }
        3977 -> {
            if ((b(((b(((b((f.dVar39) <= (0.3))) != 0) || ((b((f.dVar75) <= (DAT_0012f060))) != 0))) != 0) || ((b(((b((f.fVar33) <= (0.3))) != 0) || ((b((f32((readF32(f.param_1.plus(0x188))) - (f.fVar80))) <= (0.3))) != 0))) != 0))) != 0) 3976 else 3926
        }
        3978 -> {
            111
        }
        3979 -> {
            102
        }
        3980 -> {
            if ((b(((b((f.dVar51) < (DAT_0012f200))) != 0) && ((b((DAT_0012f1b0) < (f.dVar30))) != 0))) != 0) 3979 else 3978
        }
        3981 -> {
            111
        }
        3982 -> {
            if ((b((f.iVar20) == (1))) != 0) 3981 else 104
        }
        3983 -> {
            if ((b(((b(((b(((b((f.fVar71) < (3.5))) != 0) && ((b((DAT_0012f018) < (f.dVar39))) != 0))) != 0) && ((b(((b((f.fVar72) < (8.0))) != 0) && ((b(((b(((b((60.0) < (readF32(f.param_1.plus(0x1b0))))) != 0) && ((b((f.fVar32) < (5.0))) != 0))) != 0) && ((b((DAT_0012f030) < (readF32(f.param_1.plus(0x178))))) != 0))) != 0))) != 0))) != 0) && ((b((f.fVar61) < (readF32(f.param_1.plus(0x240))))) != 0))) != 0) 3982 else 3977
        }
        3984 -> {
            f.fVar42 = f32(f.param_12)
            3917
        }
        3985 -> {
            f.fVar34 = f32(0.5)
            3984
        }
        3986 -> {
            writeI32(f.pjVar4, 1)
            112
        }
        3987 -> {
            110
        }
        3988 -> {
            if ((b(((b((DAT_0012f210) < (f.dVar30))) != 0) && ((b((f.fVar40) < (DAT_0012f178))) != 0))) != 0) 3987 else 111
        }
        3989 -> {
            102
        }
        3990 -> {
            if ((b((f.fVar32) < (6.0))) != 0) 3989 else 111
        }
        3991 -> {
            if ((b((DAT_0012f210) < (f.dVar30))) != 0) 110 else 111
        }
        3992 -> {
            if ((b((f.dVar30) <= (-(0.3)))) != 0) 3988 else 3991
        }
        3993 -> {
            if ((b(((b((f.dVar51) < (0.3))) != 0) && ((b((f.dVar36) < (DAT_0012f1e0))) != 0))) != 0) 3992 else 111
        }
        3994 -> {
            102
        }
        3995 -> {
            if ((b((f.dVar38) <= (DAT_0012f040))) != 0) 3994 else 111
        }
        3996 -> {
            if ((b(((b(((b((f.dVar30) < (-(0.3)))) != 0) || ((b((0.3) < (f.dVar51))) != 0))) != 0) || ((b((f.iVar20) == (1))) != 0))) != 0) 3993 else 3995
        }
        3997 -> {
            if ((b(((b(((b(((b((f.fVar33) <= (0.0))) != 0) || ((b((f.dVar39) <= (DAT_0012eef8))) != 0))) != 0) || ((b((8.0) <= (f.fVar72))) != 0))) != 0) || ((b(((b(((b((readF32(f.param_1.plus(0x1b0))) <= (54.0))) != 0) || ((b((readF32(f.param_1.plus(0x178))) <= (DAT_0012f030))) != 0))) != 0) || ((b((f32((readF32(f.param_1.plus(0x188))) - (f.fVar80))) <= (DAT_0012f018))) != 0))) != 0))) != 0) 3983 else 3996
        }
        3998 -> {
            105
        }
        3999 -> {
            f.bVar13 = b((0) != 0)
            3998
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep125(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4000 -> {
            if ((b((f.iVar19) < (1))) != 0) 3999 else 3997
        }
        4001 -> {
            119
        }
        4002 -> {
            f.fVar42 = f32(f.param_12)
            4001
        }
        4003 -> {
            f.fVar34 = f32(0.5)
            4002
        }
        4004 -> {
            f.iVar21 = 2
            4003
        }
        4005 -> {
            writeI32(f.pjVar4, 2)
            103
        }
        4006 -> {
            111
        }
        4007 -> {
            if ((b(((b((6.0) < (f.fVar32))) != 0) || ((b((f.iVar20) == (1))) != 0))) != 0) 4006 else 102
        }
        4008 -> {
            if ((b(((b(((b(((b(((b(((b(((b((0.15) < (f.fVar33))) != 0) && ((b((f.dVar29) < (8.1))) != 0))) != 0) && ((b((0.15) < (f32((f.fVar71) - (readF32(f.param_1.plus(0x188))))))) != 0))) != 0) && ((b(((b((DAT_0012f030) < (f.dVar75))) != 0) && ((b((readF32(f.param_1.plus(0x1fc))) < (8.5))) != 0))) != 0))) != 0) && ((b((0.15) < (f32((readF32(f.param_1.plus(0x188))) - (f.fVar80))))) != 0))) != 0) && ((b(((b((0.3) < (f.dVar39))) != 0) && ((b((0) < (f.iVar19))) != 0))) != 0))) != 0) && ((b((48.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) 4007 else 4000
        }
        4009 -> {
            f.fVar33 = f32(f32((f.fVar71) - (f.fVar80)))
            4008
        }
        4010 -> {
            107
        }
        4011 -> {
            f.bVar13 = b((0) != 0)
            4010
        }
        4012 -> {
            if ((b((f.iVar7) < (0x241))) != 0) 4011 else 4009
        }
        4013 -> {
            113
        }
        4014 -> {
            117
        }
        4015 -> {
            if ((b(((b(((b((f.dVar51) < (0.3))) != 0) && ((b((DAT_0012f138) < (f.dVar30))) != 0))) != 0) && ((b(((b((f.fVar40) < (DAT_0012f1a0))) != 0) && ((b(((b((f.fVar32) < (9.0))) != 0) && ((b((readF32(f.param_1.plus(0x1fc))) < (9.0))) != 0))) != 0))) != 0))) != 0) 4014 else 4013
        }
        4016 -> {
            f.fVar42 = f32(f.param_12)
            4015
        }
        4017 -> {
            100
        }
        4018 -> {
            if ((b(((b(((b((f.dVar30) <= (0.3))) != 0) || ((b((DAT_0012f220) <= (f.fVar40))) != 0))) != 0) && ((b((f.dVar45) <= (DAT_0012f1d0))) != 0))) != 0) 4017 else 4013
        }
        4019 -> {
            109
        }
        4020 -> {
            if ((b(((b((DAT_0012f218) < (f.dVar51))) != 0) && ((b((f.dVar30) < (DAT_0012f210))) != 0))) != 0) 4019 else 4018
        }
        4021 -> {
            if ((b(((b((f.iVar20) != (1))) != 0) && ((b((f32((readF32(f.param_1.plus(0x1fc))) - (f.fVar72))) <= (1.2))) != 0))) != 0) 4020 else 4013
        }
        4022 -> {
            f.fVar42 = f32(f.param_12)
            4021
        }
        4023 -> {
            if ((b(((b((f.iVar7) < (0x241))) != 0) || ((b(((b(((b((8.0) <= (f.fVar32))) != 0) || ((b((f.param_14) < (0x241))) != 0))) != 0) || ((b((f.fVar42) <= (2.0))) != 0))) != 0))) != 0) 4016 else 4022
        }
        4024 -> {
            if ((b(((b(((b((0x240) < (f.iVar7))) != 0) && ((b((DAT_0012ef70) < (f.dVar39))) != 0))) != 0) || ((b(((b((0x240) < (f.param_14))) != 0) && ((b((f.fVar42) < (-(2.0)))) != 0))) != 0))) != 0) 4023 else 4012
        }
        4025 -> {
            113
        }
        4026 -> {
            109
        }
        4027 -> {
            if ((b((f.dVar30) < (-(0.35)))) != 0) 4026 else 4025
        }
        4028 -> {
            f.fVar42 = f32(f.param_12)
            4027
        }
        4029 -> {
            117
        }
        4030 -> {
            if ((b(((b((f32((readF32(f.param_1.plus(0x1fc))) - (f.fVar72))) <= (DAT_0012ef70))) != 0) && ((b((DAT_0012f1f8) <= (f.dVar30))) != 0))) != 0) 4029 else 4025
        }
        4031 -> {
            f.fVar42 = f32(f.param_12)
            4030
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep126(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4032 -> {
            if ((b(((b(((b((DAT_0012f1a8) <= (f.fVar40))) != 0) && ((b(((b((0.3) <= (f.dVar51))) != 0) && ((b(((b((5.5) <= (f.fVar32))) != 0) || ((b((f.fVar48) <= (9.2))) != 0))) != 0))) != 0))) != 0) || ((b((f.dVar30) <= (-(0.35)))) != 0))) != 0) 4028 else 4031
        }
        4033 -> {
            if ((b(((b(((b(((b((f.dVar51) < (0.35))) != 0) && ((b((0x7e0) < (f.param_14))) != 0))) != 0) && ((b((0x120) < (f.iVar7))) != 0))) != 0) && ((b(((b((0.15) < (f.dVar39))) != 0) && ((b((f.fVar40) < (DAT_0012f178))) != 0))) != 0))) != 0) 4032 else 4024
        }
        4034 -> {
            f.fVar40 = f32(f32((f.fVar40) + (f.fVar33)))
            4033
        }
        4035 -> {
            117
        }
        4036 -> {
            113
        }
        4037 -> {
            if ((b(((b((10.0) < (f.fVar48))) != 0) || ((b(((b(((b((f.iVar20) != (0))) != 0) || ((b((f.dVar30) <= (DAT_0012f1f8))) != 0))) != 0) || ((b((6.0) <= (f.fVar32))) != 0))) != 0))) != 0) 4036 else 4035
        }
        4038 -> {
            f.fVar42 = f32(f.param_12)
            4037
        }
        4039 -> {
            109
        }
        4040 -> {
            if ((b(((b((0.3) <= (f.dVar51))) != 0) && ((run { run { f.fVar42 = f32(f.param_12); f32(f.param_12) }; b((f.dVar30) <= (-(0.3))) }) != 0))) != 0) 4039 else 4038
        }
        4041 -> {
            if ((b(((b((2.4) < (f.fVar42))) != 0) && ((b(((b(((b((readF32(f.param_1.plus(0x1fc))) < (9.0))) != 0) && ((b((f.fVar72) < (8.5))) != 0))) != 0) && ((b((DAT_0012ef60) < (f32((f.fVar79) - (f.fVar32))))) != 0))) != 0))) != 0) 4040 else 4034
        }
        4042 -> {
            f.fVar42 = f32(f32((f32((f.fVar48) - (f.fVar79))) / (f32((f.fVar79) - (f.fVar32)))))
            4041
        }
        4043 -> {
            f.fVar48 = f32(readF32(f.param_1.plus(0x254)))
            4042
        }
        4044 -> {
            109
        }
        4045 -> {
            if ((b(((b(((b(((b((f.dVar45) < (4.8))) != 0) && ((b((f.fVar71) < (3.5))) != 0))) != 0) && ((b((1.2) < (f.fVar46))) != 0))) != 0) && ((b(((b((8.5) < (f.fVar72))) != 0) && ((b((6.5) < (readF32(f.param_1.plus(0x254))))) != 0))) != 0))) != 0) 4044 else 4043
        }
        4046 -> {
            f.fVar46 = f32(f32((f.fVar32) - (f.fVar71)))
            4045
        }
        4047 -> {
            f.dVar45 = f.fVar32
            4046
        }
        4048 -> {
            f.fVar32 = f32(readF32(f.param_1.plus(600)))
            4047
        }
        4049 -> {
            113
        }
        4050 -> {
            if ((b(((b((0x240) < (f.iVar7))) != 0) && ((b(((b(((b(((b((0.15) < (f.dVar39))) != 0) && ((b((-(0.3)) < (f.dVar30))) != 0))) != 0) && ((b((f.iVar21) == (0))) != 0))) != 0) && ((b((f.fVar61) < (readF32(f.param_1.plus(0x240))))) != 0))) != 0))) != 0) 4049 else 4048
        }
        4051 -> {
            f.dVar39 = f.fVar67
            4050
        }
        4052 -> {
            f.iVar7 = ((f.param_14) - (f.iVar19))
            4051
        }
        4053 -> {
            if ((b(((b((f32((f.fVar40) - (f.fVar32))) <= (0.0))) != 0) || ((b((0.3) <= (f.fVar32))) != 0))) != 0) 4052 else 3916
        }
        4054 -> {
            113
        }
        4055 -> {
            100
        }
        4056 -> {
            if ((b(((b(((b((DAT_0012f1b0) < (f.dVar30))) != 0) || ((b((f32((readF32(f.param_1.plus(0x178))) - (f.fVar71))) < (0.3))) != 0))) != 0) && ((b((readF32(f.param_1.plus(600))) < (DAT_0012f1d0))) != 0))) != 0) 4055 else 4054
        }
        4057 -> {
            if ((b(((b((f.dVar51) < (DAT_0012f1c8))) != 0) && ((b(((b((DAT_0012f1f0) < (f32((f.fVar32) - (f.fVar40))))) != 0) && ((b((DAT_0012f108) < (f.dVar30))) != 0))) != 0))) != 0) 4056 else 4053
        }
        4058 -> {
            if ((b(((b((f.dVar51) <= (DAT_0012f1c8))) != 0) || ((b((f.dVar36) <= (DAT_0012f1e8))) != 0))) != 0) 4057 else 3896
        }
        4059 -> {
            f.dVar30 = f.fVar33
            4058
        }
        4060 -> {
            f.dVar36 = f32((f.fVar40) - (f.fVar32))
            4059
        }
        4061 -> {
            f.dVar51 = f.fVar40
            4060
        }
        4062 -> {
            f.fVar32 = f32(kotlin.math.abs(f.fVar33))
            4061
        }
        4063 -> {
            f.fVar40 = f32(readF32(f.param_1.plus(0x26c)))
            4062
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep127(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4064 -> {
            f.fVar33 = f32(readF32(f.param_1.plus(0x270)))
            4063
        }
        4065 -> {
            101
        }
        4066 -> {
            if ((b(((b((f.dVar29) < (7.8))) != 0) && ((b(((b(((b((5.5) < (f.fVar71))) != 0) && ((b((f.fVar72) < (7.5))) != 0))) != 0) && ((b((48.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0))) != 0) 4065 else 4064
        }
        4067 -> {
            109
        }
        4068 -> {
            100
        }
        4069 -> {
            113
        }
        4070 -> {
            if ((b(((b(((b(((b((6.0) <= (f.fVar61))) != 0) || ((b((readF32(f.param_1.plus(0x270))) <= (-(0.3)))) != 0))) != 0) || ((b((0.3) <= (readF32(f.param_1.plus(0x26c))))) != 0))) != 0) || ((b((DAT_0012f1e0) <= (((readF32(f.param_1.plus(0x26c))) - (kotlin.math.abs(readF32(f.param_1.plus(0x270)))))))) != 0))) != 0) 4069 else 4068
        }
        4071 -> {
            if ((b(((b((f.fVar61) <= (5.0))) != 0) || ((b((2.0) <= (f32((readF32(f.param_1.plus(0x254))) - (f.fVar61))))) != 0))) != 0) 4070 else 4067
        }
        4072 -> {
            f.fVar61 = f32(readF32(f.param_1.plus(600)))
            4071
        }
        4073 -> {
            if ((b(((b((readF32(f.param_1.plus(0x1fc))) < (7.8))) != 0) && ((b((f.fVar47) < (1.0))) != 0))) != 0) 4072 else 4064
        }
        4074 -> {
            if ((b((f.dVar29) < (7.8))) != 0) 101 else 4064
        }
        4075 -> {
            if ((b(((b((f.fVar67) <= (0.25))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (60.0))) != 0))) != 0) 4066 else 4074
        }
        4076 -> {
            if ((b(((b(((b((1.0) < (f.fVar61))) != 0) && ((b((0x480) < (f.param_14))) != 0))) != 0) && ((b((f.fVar61) < (((readF32(f.param_1.plus(0x240))) + (-(0.3)))))) != 0))) != 0) 4075 else 4064
        }
        4077 -> {
            109
        }
        4078 -> {
            if ((b(((b(((b((DAT_0012f0b0) < (f.dVar29))) != 0) && ((b((f.fVar71) < (3.5))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x2c))) < (72.0))) != 0) && ((b((f32((f.fVar72) - (readF32(f.param_1.plus(0x1fc))))) < (1.0))) != 0))) != 0))) != 0) 4077 else 4076
        }
        4079 -> {
            f.dVar29 = f.fVar72
            4078
        }
        4080 -> {
            f.fVar72 = f32(readF32(f.param_1.plus(0x1f8)))
            4079
        }
        4081 -> {
            113
        }
        4082 -> {
            if ((b(((b(((b((f.fVar37) < (f.fVar80))) != 0) && ((b((f.fVar80) < (readF32(f.param_1.plus(0x188))))) != 0))) != 0) || ((b((f32((f.fVar37) / (f.fVar71))) < (0.6))) != 0))) != 0) 4081 else 4080
        }
        4083 -> {
            f.fVar80 = f32(readF32(f.param_1.plus(0x28)))
            4082
        }
        4084 -> {
            writeI32(f.pjVar4, f.iVar21)
            119
        }
        4085 -> {
            f.iVar21 = 2
            118
        }
        4086 -> {
            writeF32(f.pjVar2, f32(((readF32(f.pjVar3)) * (0.95))))
            117
        }
        4087 -> {
            if ((b((readF32(f.pjVar2)) == (readF32(f.pjVar3)))) != 0) 4086 else 117
        }
        4088 -> {
            113
        }
        4089 -> {
            if ((b(((b(((b((7.0) < (f.fVar61))) != 0) && ((b((f.fVar71) < (3.0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x174))) < (12.0))) != 0))) != 0) 4088 else 4087
        }
        4090 -> {
            f.fVar61 = f32(readF32(f.param_1.plus(0x1f8)))
            116
        }
        4091 -> {
            113
        }
        4092 -> {
            if ((b((3.5) < (f.fVar47))) != 0) 4091 else 4090
        }
        4093 -> {
            113
        }
        4094 -> {
            116
        }
        4095 -> {
            if ((b(((b((f.fVar47) <= (3.5))) != 0) && ((run { run { f.fVar61 = f32(readF32(f.param_1.plus(0x1f8))); f32(readF32(f.param_1.plus(0x1f8))) }; b((f.fVar61) <= (9.0)) }) != 0))) != 0) 4094 else 4093
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep128(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4096 -> {
            if ((b((9.0) < (readF32(f.param_1.plus(0x1fc))))) != 0) 4095 else 4092
        }
        4097 -> {
            119
        }
        4098 -> {
            writeI32(f.pjVar4, 0)
            4097
        }
        4099 -> {
            f.iVar21 = 0
            4098
        }
        4100 -> {
            if ((b(((b((((f.param_14) - (f.iVar19))) < (0x241))) != 0) || ((b(((b(((b(((b((f32((f.fVar71) - (f.fVar37))) <= (f.fVar34))) != 0) || ((b((f32((f.fVar71) - (readF32(f.param_1.plus(0x28))))) <= (f.fVar34))) != 0))) != 0) || ((b((f32((f.fVar71) - (readF32(f.param_1.plus(0x188))))) <= (f.fVar34))) != 0))) != 0) || ((b((9.5) <= (readF32(f.param_1.plus(0x254))))) != 0))) != 0))) != 0) 115 else 4096
        }
        4101 -> {
            if ((b(((b(((b(((b((f.iVar19) < (1))) != 0) || ((b((((f.param_14) - (f.iVar19))) < (0x191))) != 0))) != 0) || ((b((DAT_0012f058) <= (f32((f.fVar71) - (f.fVar37))))) != 0))) != 0) || ((b(((b((DAT_0012f058) <= (f32((f.fVar71) - (readF32(f.param_1.plus(0x28))))))) != 0) || ((b((DAT_0012f058) <= (f32((f.fVar71) - (readF32(f.param_1.plus(0x188))))))) != 0))) != 0))) != 0) 4083 else 4100
        }
        4102 -> {
            writeF32(f.param_1.plus(0x238), f32(f.fVar71))
            4101
        }
        4103 -> {
            f.iVar19 = readI32(f.param_1.plus(0x24c))
            4102
        }
        4104 -> {
            109
        }
        4105 -> {
            if ((b(((b(!((f.bVar16) != 0))) != 0) || ((b((1) < (f.iVar21))) != 0))) != 0) 4104 else 4103
        }
        4106 -> {
            119
        }
        4107 -> {
            writeI32(f.pjVar4, 2)
            4106
        }
        4108 -> {
            f.iVar21 = 2
            4107
        }
        4109 -> {
            if ((b(((b(((b(((b(((b((f.fVar47) < (1.0))) != 0) && ((b((0.35) < (f.fVar67))) != 0))) != 0) && ((b((0x120) < (((f.param_14) - (readI32(f.param_1.plus(0x24c))))))) != 0))) != 0) && ((b(((b(((b((f.fVar61) < (readF32(f.param_1.plus(0x240))))) != 0) && ((b((f.iVar21) == (0))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x1f8))) < (7.8))) != 0) && ((b(((b((readF32(f.param_1.plus(0x1fc))) < (7.8))) != 0) && ((b((readF32(f.param_1.plus(600))) < (7.5))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((f.bVar16).and(b((f.iVar20) == (0)))) != 0)) != 0))) != 0) 100 else 4105
        }
        4110 -> {
            f.dVar75 = f.fVar71
            4109
        }
        4111 -> {
            f.dVar38 = f.fVar47
            4110
        }
        4112 -> {
            f.fVar47 = f32(f32((f.fVar83) - (f.fVar71)))
            4111
        }
        4113 -> {
            f.fVar67 = f32(f32((f.fVar76) - (f.fVar79)))
            4112
        }
        4114 -> {
            f.fVar71 = f32(readF32(f.param_1.plus(0x194)))
            4113
        }
        4115 -> {
            f.fVar83 = f32(readF32(f.param_1.plus(0x160)))
            4114
        }
        4116 -> {
            f.iVar21 = 2
            4115
        }
        4117 -> {
            writeI32(f.pjVar4, 1)
            4115
        }
        4118 -> {
            f.iVar21 = 1
            4117
        }
        4119 -> {
            if ((b(((b((f.iVar20) != (1))) != 0) || ((b((3.5) <= (readF32(f.param_1.plus(0x194))))) != 0))) != 0) 4116 else 4118
        }
        4120 -> {
            if ((b((f.iVar21) == (2))) != 0) 4119 else 4115
        }
        4121 -> {
            f.pjVar4 = f.param_1.plus(0x234)
            4120
        }
        4122 -> {
            f.iVar21 = readI32(f.param_1.plus(0x234))
            4121
        }
        4123 -> {
            f.fVar76 = f32(f.fVar79)
            4122
        }
        4124 -> {
            writeI32(f.param_1.plus(0x24c), f.param_14)
            4123
        }
        4125 -> {
            writeF32(f.param_1.plus(0x248), f32(f.fVar79))
            4124
        }
        4126 -> {
            if ((b(((f.bVar16) != 0) && ((b((0.0) < (f32((f.fVar79) - (readF32(f.param_1.plus(0x248))))))) != 0))) != 0) 4125 else 4122
        }
        4127 -> {
            f.fVar76 = f32(readF32(f.param_1.plus(0x248)))
            4126
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep129(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4128 -> {
            f.fVar79 = f32(readF32(f.param_1.plus(0x1cc)))
            4127
        }
        4129 -> {
            writeI64(f.param_1.plus(0x254), (0).toLong())
            4128
        }
        4130 -> {
            99
        }
        4131 -> {
            if ((b((0xc) < (f.param_14))) != 0) 4130 else 98
        }
        4132 -> {
            writeI32(f.param_1.plus(0x224), 0)
            4131
        }
        4133 -> {
            writeI32(f.param_1.plus(0x228), readI32(f.param_1.plus(0x224)))
            4132
        }
        4134 -> {
            if ((b((readI32(f.param_1.plus(0x228))) < (readI32(f.param_1.plus(0x224))))) != 0) 4133 else 4132
        }
        4135 -> {
            writeF32(f.param_1.plus(600), f32(f32((f32((f.fVar76) + (f.param_4))) / (f32((((f.iVar21) + (1))).toDouble())))))
            4127
        }
        4136 -> {
            writeI32(f.param_1.plus(0x264), ((f.iVar21) + (1)))
            4135
        }
        4137 -> {
            writeF32(f.param_1.plus(0x268), f32(f32((f.fVar76) + (f.param_4))))
            4136
        }
        4138 -> {
            f.fVar76 = f32(readF32(f.param_1.plus(0x268)))
            4137
        }
        4139 -> {
            f.iVar21 = readI32(f.param_1.plus(0x264))
            4138
        }
        4140 -> {
            writeF32(f.param_1.plus(0x254), f32(f32((f32((f.fVar76) + (f.param_4))) / (f32((((f.iVar21) + (1))).toDouble())))))
            4127
        }
        4141 -> {
            writeI32(f.param_1.plus(0x25c), ((f.iVar21) + (1)))
            4140
        }
        4142 -> {
            writeF32(f.param_1.plus(0x260), f32(f32((f.fVar76) + (f.param_4))))
            4141
        }
        4143 -> {
            f.fVar76 = f32(readF32(f.param_1.plus(0x260)))
            4142
        }
        4144 -> {
            f.iVar21 = readI32(f.param_1.plus(0x25c))
            4143
        }
        4145 -> {
            if ((b((f.param_4) <= (f.fVar79))) != 0) 4139 else 4144
        }
        4146 -> {
            f.fVar79 = f32(readF32(f.param_1.plus(0x1cc)))
            4145
        }
        4147 -> {
            98
        }
        4148 -> {
            if ((b((f.param_14) < (0xd))) != 0) 4147 else 99
        }
        4149 -> {
            writeI32(f.param_1.plus(0x224), ((readI32(f.param_1.plus(0x224))) + (1)))
            4148
        }
        4150 -> {
            if ((b((2.8) <= (f.dVar41))) != 0) 4134 else 4149
        }
        4151 -> {
            f.fVar37 = f32(f.param_5)
            4150
        }
        4152 -> {
            writeF32(f.param_1.plus(0x27c), f32(f.param_5))
            4151
        }
        4153 -> {
            writeF32(f.param_1.plus(0x24), f32(f.param_5))
            4152
        }
        4154 -> {
            if ((b(((b((f.param_5) < (f.fVar37))) != 0) && ((b((0.0) < (f.fVar37))) != 0))) != 0) 4153 else 4150
        }
        4155 -> {
            f.fVar37 = f32(readF32(f.param_1.plus(0x24)))
            4154
        }
        4156 -> {
            writeF32(f.param_1.plus(0x1a4), f32(f.param_8))
            4155
        }
        4157 -> {
            writeF32(f.param_1.plus(0x1a8), f32(f.param_8))
            4156
        }
        4158 -> {
            writeI32(f.param_1.plus(0x1a0), 0)
            4157
        }
        4159 -> {
            writeI32(f.param_1.plus(0x21c), f.iVar19)
            4158
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep130(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4160 -> {
            if ((b((readI32(f.param_1.plus(0x21c))) < (f.iVar19))) != 0) 4159 else 4158
        }
        4161 -> {
            f.iVar19 = f.iVar21
            4160
        }
        4162 -> {
            writeI32(f.param_1.plus(0x1ac), f.iVar21)
            4161
        }
        4163 -> {
            if ((b((readI32(f.param_1.plus(0x1ac))) < (f.iVar21))) != 0) 4162 else 4160
        }
        4164 -> {
            f.iVar19 = readI32(f.param_1.plus(0x1ac))
            4163
        }
        4165 -> {
            f.iVar21 = readI32(f.param_1.plus(0x1a0))
            4164
        }
        4166 -> {
            writeI32(f.param_1.plus(0x1a0), ((readI32(f.param_1.plus(0x1a0))) + (1)))
            4155
        }
        4167 -> {
            if ((b((DAT_0012ef70) <= (f32((f.fVar79) - (f.fVar37))))) != 0) 4165 else 4166
        }
        4168 -> {
            f.fVar79 = f32(f.param_8)
            4167
        }
        4169 -> {
            writeF32(f.param_1.plus(0x1a8), f32(f.param_8))
            4168
        }
        4170 -> {
            if ((b((readF32(f.param_1.plus(0x1a8))) < (f.param_8))) != 0) 4169 else 4167
        }
        4171 -> {
            f.fVar79 = f32(readF32(f.param_1.plus(0x1a8)))
            4170
        }
        4172 -> {
            f.fVar37 = f32(f.param_8)
            4171
        }
        4173 -> {
            writeF32(f.param_1.plus(0x1a4), f32(f.param_8))
            4172
        }
        4174 -> {
            if ((b((f.param_8) < (readF32(f.param_1.plus(0x1a4))))) != 0) 4173 else 4171
        }
        4175 -> {
            f.fVar37 = f32(readF32(f.param_1.plus(0x1a4)))
            4174
        }
        4176 -> {
            f.fVar37 = f32(f.param_5)
            4150
        }
        4177 -> {
            writeI32(f.param_1.plus(0x14), f.uVar6)
            4176
        }
        4178 -> {
            writeF32(f.param_1.plus(0x27c), f32(f.param_5))
            4177
        }
        4179 -> {
            writeI32(f.param_1.plus(0x28), f.uVar27)
            4178
        }
        4180 -> {
            f.uVar6 = readI32(f.param_1.plus(0x27c))
            4179
        }
        4181 -> {
            writeI32(f.param_1.plus(0x188), readI32(f.param_1.plus(0x28)))
            4180
        }
        4182 -> {
            writeI32(f.param_1.plus(0x1ac), 0)
            4181
        }
        4183 -> {
            writeF32(f.param_1.plus(0x24), f32(f.param_5))
            4182
        }
        4184 -> {
            f.uVar27 = readI32(f.param_1.plus(0x24))
            4183
        }
        4185 -> {
            writeI64(f.param_1.plus(0x1a4), f.uVar11)
            4184
        }
        4186 -> {
            writeF32(f.param_1.plus(0x1b0), f32(f32((f32((f.fVar37) + (f32((f.iVar21).toDouble())))) / (f32((((f.param_14) / (0x120))).toDouble())))))
            4185
        }
        4187 -> {
            writeI32(f.param_1.plus(0x1a0), 0)
            4186
        }
        4188 -> {
            writeF32(f.param_1.plus(0x1b4), f32(f32((f.fVar37) + (f32((f.iVar21).toDouble())))))
            4187
        }
        4189 -> {
            f.fVar37 = f32(readF32(f.param_1.plus(0x1b4)))
            4188
        }
        4190 -> {
            f.uVar11 = DAT_0012f1d8
            4189
        }
        4191 -> {
            writeI32(f.param_1.plus(0x21c), f.iVar21)
            4190
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep131(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4192 -> {
            if ((b((readI32(f.param_1.plus(0x21c))) < (f.iVar21))) != 0) 4191 else 4190
        }
        4193 -> {
            f.iVar21 = readI32(f.param_1.plus(0x1ac))
            4192
        }
        4194 -> {
            if ((b(((b((f.param_14) < (5))) != 0) || ((b((((f.param_14) % (0x120))) != (0))) != 0))) != 0) 4175 else 4193
        }
        4195 -> {
            writeF32(f.param_1.plus(0x168), f32(f.local_17c))
            4194
        }
        4196 -> {
            writeI32(f.param_1.plus(0x16c), f.param_14)
            4195
        }
        4197 -> {
            f.local_17c = f32(f32(((f.dVar41) + (0.6))))
            4196
        }
        4198 -> {
            if ((b(((b((3) < (f.param_14))) != 0) && ((b((f.local_17c) < (f.param_4))) != 0))) != 0) 4197 else 4194
        }
        4199 -> {
            f.local_17c = f32(readF32(f.param_1.plus(0x168)))
            4198
        }
        4200 -> {
            f.fVar26 = f32(f.param_7)
            4199
        }
        4201 -> {
            writeF32(f.param_1.plus(0x284), f32(f.param_7))
            4200
        }
        4202 -> {
            writeF32(f.param_1.plus(0x15c), f32(f.param_7))
            4201
        }
        4203 -> {
            if ((b(((b(((b((0.0) < (f.param_7))) != 0) && ((b((0x4f) < (f.param_14))) != 0))) != 0) && ((b((f.param_7) < (f.fVar26))) != 0))) != 0) 4202 else 4199
        }
        4204 -> {
            f.fVar26 = f32(readF32(f.param_1.plus(0x15c)))
            4203
        }
        4205 -> {
            f.param_6 = f32(f.fVar26)
            4204
        }
        4206 -> {
            f.fVar26 = f32(f.param_6)
            4205
        }
        4207 -> {
            writeF32(f.param_1.plus(0x280), f32(f.param_6))
            4206
        }
        4208 -> {
            writeF32(f.param_1.plus(0x158), f32(f.param_6))
            4207
        }
        4209 -> {
            if ((b(((b(((b((0.0) < (f.param_6))) != 0) && ((b((0x17) < (f.param_14))) != 0))) != 0) && ((b((f.param_6) < (f.fVar26))) != 0))) != 0) 4208 else 4205
        }
        4210 -> {
            f.fVar26 = f32(readF32(f.param_1.plus(0x158)))
            4209
        }
        4211 -> {
            writeF32(f.param_1.plus(0x298), f32(f.param_4))
            4210
        }
        4212 -> {
            if ((b(((b((f.param_4) < (readF32(f.param_1.plus(0x298))))) != 0) && ((b(((f.bVar12).and(b((0.0) < (readF32(f.param_1.plus(0x298)))))) != 0)) != 0))) != 0) 4211 else 4210
        }
        4213 -> {
            writeF32(f.param_1.plus(0x19c), f32(f.param_4))
            4212
        }
        4214 -> {
            if ((b(((b((0.0) < (readF32(f.param_1.plus(0x19c))))) != 0) && ((b(((f.bVar14).and(b((f.param_4) < (readF32(f.param_1.plus(0x19c)))))) != 0)) != 0))) != 0) 4213 else 4212
        }
        4215 -> {
            f.fVar61 = f32(f.param_4)
            4214
        }
        4216 -> {
            writeF32(f.param_1.plus(0x23c), f32(f.param_4))
            4215
        }
        4217 -> {
            if ((b((f.param_4) < (readF32(f.param_1.plus(0x23c))))) != 0) 4216 else 4214
        }
        4218 -> {
            f.fVar61 = f32(readF32(f.param_1.plus(0x23c)))
            4217
        }
        4219 -> {
            97
        }
        4220 -> {
            if ((b(((b(!((f.bVar13) != 0))) != 0) && ((b(!((f.bVar17) != 0))) != 0))) != 0) 4219 else 95
        }
        4221 -> {
            writeF32(f.param_1.plus(0x218), f32(f.param_4))
            4220
        }
        4222 -> {
            96
        }
        4223 -> {
            writeF32(f.param_1.plus(0x290), f32(f.fVar26))
            4222
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep132(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4224 -> {
            writeF32(f.param_1.plus(0x28c), f32(f.fVar61))
            4223
        }
        4225 -> {
            if ((b((0xc) < (f.param_14))) != 0) 4224 else 94
        }
        4226 -> {
            f.fVar26 = f32(f.param_7)
            4194
        }
        4227 -> {
            f.fVar61 = f32(50.0)
            4226
        }
        4228 -> {
            f.local_17c = f32(0.0)
            4227
        }
        4229 -> {
            writeI32(f.param_1.plus(0x244), f.uVar27)
            4228
        }
        4230 -> {
            writeI32(f.param_1.plus(0x23c), 0x42480000)
            4229
        }
        4231 -> {
            f.uVar27 = readI32(f.param_1.plus(0x23c))
            4230
        }
        4232 -> {
            writeF32(f.param_1.plus(0x240), f32(readF32(f.param_1.plus(0x244))))
            4231
        }
        4233 -> {
            if ((b(((b(uLt(((f.param_14) - (0x480)), 0x6c0))) != 0) && ((b((readF32(f.param_1.plus(0x244))) < (readF32(f.param_1.plus(0x240))))) != 0))) != 0) 4232 else 4231
        }
        4234 -> {
            writeF32(f.param_1.plus(0x284), f32(f.param_7))
            4233
        }
        4235 -> {
            writeI32(f.param_1.plus(0x164), f.uVar27)
            4234
        }
        4236 -> {
            writeI32(f.param_1.plus(0x180), readI32(f.param_1.plus(0x164)))
            4235
        }
        4237 -> {
            writeF32(f.param_1.plus(0x15c), f32(f.param_7))
            4236
        }
        4238 -> {
            f.uVar27 = readI32(f.param_1.plus(0x15c))
            4237
        }
        4239 -> {
            writeF32(f.param_1.plus(0x1c), f32(f32((f.fVar26) / (f.fVar61))))
            4238
        }
        4240 -> {
            if ((b((f.param_14) < (0x7e1))) != 0) 4239 else 4238
        }
        4241 -> {
            writeF32(f.param_1.plus(0x160), f32(f32((f.fVar37) / (f.fVar61))))
            4240
        }
        4242 -> {
            writeF32(f.param_1.plus(0x178), f32(f32((f.fVar79) / (f.fVar61))))
            4241
        }
        4243 -> {
            writeF32(f.param_1.plus(0x194), f32(f32((f.fVar26) / (f.fVar61))))
            4242
        }
        4244 -> {
            if ((b(((f.lVar18).toInt()) != (0x5c))) != 0) 4251 else 4243
        }
        4245 -> {
            f.fVar37 = f32(f32((f.fVar37) + (readF32(f.param_1.plus((f.lVar10).toInt())))))
            4244
        }
        4246 -> {
            f.fVar79 = f32(f32((f.fVar79) + (readF32(f.param_1.plus((f.lVar9).toInt())))))
            4245
        }
        4247 -> {
            f.fVar26 = f32(f32((f.fVar26) + (readF32(f.param_1.plus((f.lVar8).toInt())))))
            4246
        }
        4248 -> {
            f.lVar18 = ((f.lVar18) + ((4).toLong()))
            4247
        }
        4249 -> {
            f.lVar10 = ((f.lVar18) + ((0xfc).toLong()))
            4248
        }
        4250 -> {
            f.lVar9 = ((f.lVar18) + ((0xa0).toLong()))
            4249
        }
        4251 -> {
            f.lVar8 = ((f.lVar18) + ((0x44).toLong()))
            4250
        }
        4252 -> {
            writeI32(f.param_1.plus(0x17c), f.uVar27)
            4251
        }
        4253 -> {
            writeF32(f.param_1.plus(0x280), f32(f.param_6))
            4252
        }
        4254 -> {
            writeF32(f.param_1.plus(0x158), f32(f.param_6))
            4253
        }
        4255 -> {
            writeI32(f.param_1.plus(0x168), 0)
            4254
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep133(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4256 -> {
            writeI32(f.param_1.plus(0x154), readI32(f.param_1.plus(0x284)))
            4255
        }
        4257 -> {
            writeI32(f.param_1.plus(0xf8), readI32(f.param_1.plus(0x280)))
            4256
        }
        4258 -> {
            writeI32(f.param_1.plus(0x9c), readI32(f.param_1.plus(0x27c)))
            4257
        }
        4259 -> {
            f.fVar37 = f32(0.0)
            4258
        }
        4260 -> {
            writeF32(f.param_1.plus(0x174), f32(f32((f32((f.fVar37) + (readF32(f.param_1.plus(0x168))))) / (f.fVar61))))
            4259
        }
        4261 -> {
            f.fVar79 = f32(0.0)
            4260
        }
        4262 -> {
            f.fVar26 = f32(0.0)
            4261
        }
        4263 -> {
            f.lVar18 = 0
            4262
        }
        4264 -> {
            writeF32(f.param_1.plus(0x170), f32(f32((f.fVar37) + (readF32(f.param_1.plus(0x168))))))
            4263
        }
        4265 -> {
            f.uVar27 = readI32(f.param_1.plus(0x158))
            4264
        }
        4266 -> {
            writeI32(f.param_1.plus(0x184), readI32(f.param_1.plus(0x17c)))
            4265
        }
        4267 -> {
            f.fVar37 = f32(readF32(f.param_1.plus(0x170)))
            4266
        }
        4268 -> {
            f.fVar61 = f32(f32((((f.param_14) / (0x120))).toDouble()))
            4267
        }
        4269 -> {
            if ((b(((f.lVar18).toInt()) != (0))) != 0) 4274 else 4268
        }
        4270 -> {
            writeI32(f.pjVar4.plus(0xb4), readI32(f.pjVar4.plus(0xb8)))
            4269
        }
        4271 -> {
            writeI32(f.pjVar4.plus(0x58), readI32(f.pjVar4.plus(0x5c)))
            4270
        }
        4272 -> {
            writeI32(f.pjVar4.plus(-(4)), readI32(f.pjVar4))
            4271
        }
        4273 -> {
            f.lVar18 = ((f.lVar18) + ((4).toLong()))
            4272
        }
        4274 -> {
            f.pjVar4 = f.param_1.plus((f.lVar18).toInt()).plus(0xa0)
            4273
        }
        4275 -> {
            f.lVar18 = -(0x58)
            4274
        }
        4276 -> {
            95
        }
        4277 -> {
            if ((b(((f.bVar13) != 0) || ((f.bVar17) != 0))) != 0) 4276 else 97
        }
        4278 -> {
            writeF32(f.param_1.plus(0x218), f32(f.param_4))
            4277
        }
        4279 -> {
            writeF32(f.param_1.plus(0x1f0), f32(f32((f32((f.fVar61) + (readF32(f.param_1.plus(0x1f0))))) - (f.param_4))))
            4278
        }
        4280 -> {
            writeI32(f.param_1.plus(500), ((f.iVar21) + (1)))
            4279
        }
        4281 -> {
            94
        }
        4282 -> {
            writeI64(f.param_1.plus(0x1f0), (0).toLong())
            4281
        }
        4283 -> {
            writeF32(f.param_1.plus(0x1d4), f32(f32((readF32(f.param_1.plus(0x1d4))) + (readF32(f.param_1.plus(0x1f0))))))
            4282
        }
        4284 -> {
            writeF32(f.param_1.plus(0x1e4), f32(f32((readF32(f.param_1.plus(0x1e4))) + (f32((f.iVar21).toDouble())))))
            4283
        }
        4285 -> {
            writeI32(f.param_1.plus(0x204), f.iVar22)
            4284
        }
        4286 -> {
            f.iVar22 = ((f.iVar22) + (1))
            4285
        }
        4287 -> {
            if ((b((4) < (f.iVar21))) != 0) 4286 else 4282
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep134(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4288 -> {
            if ((b((DAT_0012f020) < (f32((f.fVar61) - (f.param_4))))) != 0) 4287 else 4280
        }
        4289 -> {
            f.iVar21 = readI32(f.param_1.plus(500))
            4288
        }
        4290 -> {
            writeI64(f.param_1.plus(0x1e8), (0).toLong())
            4289
        }
        4291 -> {
            writeF32(f.param_1.plus(0x1e0), f32(f32((readF32(f.param_1.plus(0x1e0))) + (f32((f.iVar21).toDouble())))))
            4290
        }
        4292 -> {
            writeF32(f.param_1.plus(0x1d0), f32(f32((readF32(f.param_1.plus(0x1d0))) + (readF32(f.param_1.plus(0x1e8))))))
            4291
        }
        4293 -> {
            writeI32(f.param_1.plus(0x200), f.iVar23)
            4292
        }
        4294 -> {
            f.iVar23 = ((f.iVar23) + (1))
            4293
        }
        4295 -> {
            if ((b((4) < (f.iVar21))) != 0) 4294 else 4290
        }
        4296 -> {
            writeF32(f.param_1.plus(0x1e8), f32(f32((f32((f.fVar61) + (readF32(f.param_1.plus(0x1e8))))) - (f.param_4))))
            4289
        }
        4297 -> {
            writeI32(f.param_1.plus(0x1ec), ((f.iVar21) + (1)))
            4296
        }
        4298 -> {
            if ((b((f32((f.fVar61) - (f.param_4))) <= (DAT_0012f018))) != 0) 4295 else 4297
        }
        4299 -> {
            f.iVar21 = readI32(f.param_1.plus(0x1ec))
            4298
        }
        4300 -> {
            f.fVar61 = f32(readF32(f.param_1.plus(0x218)))
            4299
        }
        4301 -> {
            94
        }
        4302 -> {
            if ((b((f.param_14) < (0xd))) != 0) 4301 else 96
        }
        4303 -> {
            writeF32(f.param_1.plus(0x290), f32(f32((readF32(f.param_1.plus(0x214))) / (f.fVar61))))
            4302
        }
        4304 -> {
            writeF32(f.param_1.plus(0x28c), f32(f32((readF32(f.param_1.plus(0x20c))) / (f.fVar61))))
            4303
        }
        4305 -> {
            f.fVar61 = f32(f32((readI32(f.param_1.plus(0x288))).toDouble()))
            4304
        }
        4306 -> {
            if ((b((readI32(f.param_1.plus(0x288))) < (1))) != 0) 4225 else 4305
        }
        4307 -> {
            f.fVar26 = f32(f.param_4)
            4306
        }
        4308 -> {
            writeF32(f.param_1.plus(0x210), f32(f.param_4))
            4307
        }
        4309 -> {
            if ((b((f.fVar26) < (f.param_4))) != 0) 4308 else 4306
        }
        4310 -> {
            f.fVar26 = f32(readF32(f.param_1.plus(0x210)))
            4309
        }
        4311 -> {
            f.fVar61 = f32(f.param_4)
            4310
        }
        4312 -> {
            writeF32(f.param_1.plus(0x208), f32(f.param_4))
            4311
        }
        4313 -> {
            if ((b((f.param_4) < (readF32(f.param_1.plus(0x208))))) != 0) 4312 else 4310
        }
        4314 -> {
            f.fVar61 = f32(readF32(f.param_1.plus(0x208)))
            4313
        }
        4315 -> {
            f.fVar26 = f32(0.0)
            4306
        }
        4316 -> {
            writeI32(f.param_1.plus(0x208), 0x42c80000)
            4315
        }
        4317 -> {
            writeF32(f.param_1.plus(0x214), f32(f32((readF32(f.param_1.plus(0x214))) + (f.fVar26))))
            4316
        }
        4318 -> {
            writeI32(f.param_1.plus(0x210), 0)
            4317
        }
        4319 -> {
            f.fVar61 = f32(100.0)
            4318
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep135(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4320 -> {
            writeF32(f.param_1.plus(0x20c), f32(f.fVar61))
            4319
        }
        4321 -> {
            f.fVar26 = f32(readF32(f.param_1.plus(0x210)))
            4320
        }
        4322 -> {
            f.fVar61 = f32(f32((readF32(f.param_1.plus(0x20c))) + (readF32(f.param_1.plus(0x208)))))
            4321
        }
        4323 -> {
            f.fVar61 = f32(f32((readF32(f.param_1.plus(0x20c))) + (f32((f32((readF32(f.param_1.plus(0x208))) + (f.fVar61))) * (f.fVar34)))))
            4321
        }
        4324 -> {
            if ((b(((b((0x240) < (f.param_14))) != 0) || ((b((2.5) <= (readF32(f.param_1.plus(0x19c))))) != 0))) != 0) 4322 else 4323
        }
        4325 -> {
            writeF32(f.param_1.plus(0x1dc), f32(f32((readF32(f.param_1.plus(0x1e4))) / (f32((f.iVar22).toDouble())))))
            4324
        }
        4326 -> {
            if ((b((0) < (f.iVar22))) != 0) 4325 else 4324
        }
        4327 -> {
            writeF32(f.param_1.plus(0x1d8), f32(f32((readF32(f.param_1.plus(0x1e0))) / (f32((f.iVar23).toDouble())))))
            4326
        }
        4328 -> {
            if ((b((0) < (f.iVar23))) != 0) 4327 else 4326
        }
        4329 -> {
            writeI32(f.param_1.plus(0x288), ((readI32(f.param_1.plus(0x288))) + (1)))
            4328
        }
        4330 -> {
            if ((b(((f.bVar13) != 0) || ((f.bVar17) != 0))) != 0) 4314 else 4329
        }
        4331 -> {
            f.bVar13 = b((b((f.param_14) < (1))) != 0)
            4330
        }
        4332 -> {
            f.bVar17 = b((b((((f.param_14) % (0x120))) != (0))) != 0)
            4331
        }
        4333 -> {
            writeF32(f.param_1.plus(0x270), f32(f32((readF32(f.param_1.plus(0x1d4))) / (readF32(f.param_1.plus(0x1e4))))))
            4332
        }
        4334 -> {
            writeF32(f.param_1.plus(0x1fc), f32(f32((readF32(f.param_1.plus(0x1e4))) / (f32((f.iVar22).toDouble())))))
            4333
        }
        4335 -> {
            if ((b((0) < (f.iVar22))) != 0) 4334 else 4332
        }
        4336 -> {
            f.iVar22 = readI32(f.param_1.plus(0x204))
            4335
        }
        4337 -> {
            writeF32(f.param_1.plus(0x26c), f32(f32((readF32(f.param_1.plus(0x1d0))) / (readF32(f.param_1.plus(0x1e0))))))
            4336
        }
        4338 -> {
            writeF32(f.param_1.plus(0x1f8), f32(f32((readF32(f.param_1.plus(0x1e0))) / (f32((f.iVar23).toDouble())))))
            4337
        }
        4339 -> {
            if ((b((0) < (f.iVar23))) != 0) 4338 else 4336
        }
        4340 -> {
            f.iVar23 = readI32(f.param_1.plus(0x200))
            4339
        }
        4341 -> {
            92
        }
        4342 -> {
            91
        }
        4343 -> {
            if ((b((readI32(f.param_1.plus(0x18))) == (0))) != 0) 4342 else 4341
        }
        4344 -> {
            if ((b(((b((f.iVar20) == (1))) != 0) && ((b(((b(((b((readF32(f.param_1.plus(600))) < (7.5))) != 0) && ((b((12.0) < (readF32(f.param_1.plus(0x254))))) != 0))) != 0) && ((b((0.6) < (f32((readF32(f.param_1.plus(600))) + (f32((f32((readF32(f.param_1.plus(0x254))) - (f.fVar61))) - (f.fVar61))))))) != 0))) != 0))) != 0) 4343 else 93
        }
        4345 -> {
            writeI32(f.param_1.plus(0x22c), readI32(f.param_1.plus(0x20)))
            93
        }
        4346 -> {
            writeI32(f.param_1.plus(0x230), readI32(f.param_1.plus(0x20)))
            4345
        }
        4347 -> {
            writeI32(f.param_1.plus(0x198), 0)
            4346
        }
        4348 -> {
            f.iVar20 = 0
            4347
        }
        4349 -> {
            93
        }
        4350 -> {
            if ((b(((b(((b((4.8) < (readF32(f.param_1.plus(600))))) != 0) && ((b((readF32(f.param_1.plus(0x254))) < (7.8))) != 0))) != 0) && ((b(((b((72.0) < (readF32(f.param_1.plus(0x1b0))))) != 0) || ((b(((b((DAT_0012f1d0) < (readF32(f.param_1.plus(600))))) != 0) && ((b((60.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0))) != 0))) != 0) 4349 else 91
        }
        4351 -> {
            90
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep136(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4352 -> {
            if ((b(((b((DAT_0012f1c8) <= (f.fVar79))) != 0) || ((b(((b((f.fVar76) <= (-(0.3)))) != 0) || ((b((readI32(f.param_1.plus(0x18))) != (0))) != 0))) != 0))) != 0) 4351 else 4350
        }
        4353 -> {
            if ((b(((b((f.iVar20) == (1))) != 0) || ((b((f.fVar37) < (f.fVar26))) != 0))) != 0) 4352 else 93
        }
        4354 -> {
            if ((b((f.dVar38) <= (DAT_0012f1c0))) != 0) 90 else 4353
        }
        4355 -> {
            f.iVar20 = 1
            93
        }
        4356 -> {
            93
        }
        4357 -> {
            writeI32(f.param_1.plus(0x230), readI32(f.param_1.plus(0x20)))
            4356
        }
        4358 -> {
            writeF32(f.param_1.plus(0x22c), f32(f.fVar37))
            4357
        }
        4359 -> {
            writeI32(f.param_1.plus(0x198), 0)
            4358
        }
        4360 -> {
            f.iVar20 = 0
            4359
        }
        4361 -> {
            if ((b(((b(((b(((b(((b(((b((f.fVar26) <= (5.3))) != 0) || ((b((8.2) <= (readF32(f.param_1.plus(0x254))))) != 0))) != 0) || ((b((60.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) && ((b(((b((f.fVar26) <= (6.0))) != 0) || ((b((8.6) <= (readF32(f.param_1.plus(0x254))))) != 0))) != 0))) != 0) && ((b(((b((f.fVar26) <= (6.5))) != 0) || ((b(((b((11.0) <= (readF32(f.param_1.plus(0x254))))) != 0) || ((b((f32((readF32(f.param_1.plus(0x160))) - (readF32(f.param_1.plus(0x194))))) <= (1.2))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.fVar26) <= (5.3))) != 0) || ((b(((b((8.0) <= (readF32(f.param_1.plus(0x254))))) != 0) || ((b((DAT_0012ef60) <= (f32((readF32(f.param_1.plus(0x160))) - (readF32(f.param_1.plus(0x194))))))) != 0))) != 0))) != 0))) != 0) 4360 else 92
        }
        4362 -> {
            f.fVar26 = f32(readF32(f.param_1.plus(600)))
            4361
        }
        4363 -> {
            if ((b(((b(((b(((b((f.fVar26) < (f.fVar37))) != 0) || ((b((DAT_0012f1b8) <= (kotlin.math.abs(f.fVar76)))) != 0))) != 0) || ((b((f.dVar38) <= (DAT_0012f028))) != 0))) != 0) || ((b(((b((f.iVar20) != (1))) != 0) || ((b((readI32(f.param_1.plus(0x18))) != (0))) != 0))) != 0))) != 0) 4354 else 4362
        }
        4364 -> {
            f.dVar38 = ((f.fVar79) - (kotlin.math.abs(f.fVar76)))
            4363
        }
        4365 -> {
            f.fVar37 = f32(f.fVar26)
            4364
        }
        4366 -> {
            writeF32(f.param_1.plus(0x22c), f32(f.fVar26))
            4365
        }
        4367 -> {
            writeF32(f.param_1.plus(0x230), f32(f.fVar26))
            4366
        }
        4368 -> {
            writeI32(f.param_1.plus(0x198), 0)
            4367
        }
        4369 -> {
            f.iVar20 = 0
            4368
        }
        4370 -> {
            f.fVar26 = f32(readF32(f.param_1.plus(0x20)))
            4369
        }
        4371 -> {
            f.iVar20 = 1
            4364
        }
        4372 -> {
            if ((b((readI32(f.param_1.plus(0x18))) == (0))) != 0) 4370 else 4371
        }
        4373 -> {
            if ((b(((b(((b(((b((f.fVar79) < (0.3))) != 0) && ((b((f32((f.fVar79) + (f.fVar76))) < (DAT_0012f1a0))) != 0))) != 0) || ((b((f32((f.fVar79) + (f.fVar76))) < (DAT_0012f1a8))) != 0))) != 0) && ((b((DAT_0012f1b0) < (f.fVar76))) != 0))) != 0) 4372 else 4364
        }
        4374 -> {
            f.iVar20 = 1
            4373
        }
        4375 -> {
            f.fVar76 = f32(readF32(f.param_1.plus(0x270)))
            4374
        }
        4376 -> {
            f.fVar79 = f32(readF32(f.param_1.plus(0x26c)))
            4375
        }
        4377 -> {
            f.fVar42 = f32(f.param_12)
            88
        }
        4378 -> {
            f.fVar26 = f32(f.fVar37)
            4377
        }
        4379 -> {
            f.fVar34 = f32(0.5)
            4378
        }
        4380 -> {
            writeF32(f.pjVar2, f32(f.fVar37))
            51
        }
        4381 -> {
            writeI32(f.pjVar4, 1)
            4380
        }
        4382 -> {
            63
        }
        4383 -> {
            writeI32(f.pjVar4, 1)
            4382
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep137(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4384 -> {
            writeF32(f.pjVar3, f32(f.fVar37))
            50
        }
        4385 -> {
            f.fVar37 = f32(f32(((((((f.dVar75) + (f.dVar29))) / (f.dVar75))) + (f.dVar38))))
            4384
        }
        4386 -> {
            if ((b((6.8) < (f.fVar83))) != 0) 49 else 4381
        }
        4387 -> {
            f.dVar29 = DAT_0012f180
            4386
        }
        4388 -> {
            82
        }
        4389 -> {
            if ((b(((b(((b(((b((7.8) <= (f.fVar83))) != 0) || ((run { run { f.dVar75 = readF32(f.param_1.plus(600)); readF32(f.param_1.plus(600)) }; b((f.dVar75) <= (DAT_0012f150)) }) != 0))) != 0) || ((b(((b((f.fVar67) <= (48.0))) != 0) || ((b(((b((7.8) <= (readF32(f.param_1.plus(0x1fc))))) != 0) || ((b((0.3) < (f.fVar47))) != 0))) != 0))) != 0))) != 0) || ((b((7.0) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) 4388 else 4387
        }
        4390 -> {
            88
        }
        4391 -> {
            f.fVar42 = f32(f.param_12)
            4390
        }
        4392 -> {
            f.fVar26 = f32(f.fVar37)
            4391
        }
        4393 -> {
            writeF32(f.pjVar2, f32(f.fVar37))
            4392
        }
        4394 -> {
            writeI32(f.pjVar4, 1)
            4393
        }
        4395 -> {
            if ((b(((b(((b(((b((f.fVar71) < (4.5))) != 0) && ((b((3.8) < (f.fVar71))) != 0))) != 0) && ((b((DAT_0012ef70) < (f32((f.fVar79) - (f.fVar71))))) != 0))) != 0) && ((b((f.fVar67) < (66.0))) != 0))) != 0) 4394 else 4389
        }
        4396 -> {
            88
        }
        4397 -> {
            f.fVar42 = f32(f.param_12)
            4396
        }
        4398 -> {
            f.fVar37 = f32(f.fVar26)
            4397
        }
        4399 -> {
            writeF32(f.pjVar2, f32(f.fVar26))
            4398
        }
        4400 -> {
            writeI32(f.pjVar4, 1)
            4399
        }
        4401 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4400
        }
        4402 -> {
            f.fVar26 = f32(f32(((((((f.fVar76) + (-(4.5)))) / (f.fVar76))) + (f.dVar38))))
            4401
        }
        4403 -> {
            if ((b(((b((5.0) < (f.fVar76))) != 0) && ((b((5.6) < (f.dVar75))) != 0))) != 0) 4402 else 4395
        }
        4404 -> {
            88
        }
        4405 -> {
            f.fVar42 = f32(f.param_12)
            4404
        }
        4406 -> {
            f.fVar37 = f32(f.fVar26)
            4405
        }
        4407 -> {
            writeF32(f.pjVar2, f32(f.fVar26))
            4406
        }
        4408 -> {
            writeI32(f.pjVar4, 1)
            48
        }
        4409 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4408
        }
        4410 -> {
            f.fVar26 = f32(((f.fVar37) + (((2.0) / (f.fVar71)))))
            4409
        }
        4411 -> {
            82
        }
        4412 -> {
            48
        }
        4413 -> {
            writeI32(f.pjVar4, 1)
            4412
        }
        4414 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4413
        }
        4415 -> {
            f.fVar26 = f32(f32(((((((f.dVar29) + (f.dVar75))) / (f.dVar75))) + (f.dVar38))))
            4414
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep138(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4416 -> {
            f.dVar29 = -(5.3)
            4415
        }
        4417 -> {
            if ((b(!((f.bVar13) != 0))) != 0) 4416 else 4415
        }
        4418 -> {
            f.bVar13 = b((b((f.fVar42) < (0.6))) != 0)
            4417
        }
        4419 -> {
            if ((b(((b((f.fVar47) < (f.fVar34))) != 0) && ((run { run { f.bVar13 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar42).isNaN())) != 0)) }) != 0))) != 0) 4418 else 4417
        }
        4420 -> {
            f.bVar13 = b((0) != 0)
            4419
        }
        4421 -> {
            f.dVar29 = -(5.1)
            4420
        }
        4422 -> {
            if ((b((f.fVar61) <= (6.0))) != 0) 4421 else 4420
        }
        4423 -> {
            f.dVar29 = -(5.5)
            4422
        }
        4424 -> {
            if ((b(((b(((b((5.0) <= (f.fVar71))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (7.0))) != 0))) != 0) && ((b(((b((f32((f.fVar79) - (f.fVar71))) <= (0.6))) != 0) || ((b((f.fVar61) <= (6.0))) != 0))) != 0))) != 0) 4423 else 4411
        }
        4425 -> {
            if ((b(((b((readF32(f.param_1.plus(0x174))) <= (15.0))) != 0) || ((b((f.fVar71) <= (6.0))) != 0))) != 0) 4424 else 4410
        }
        4426 -> {
            if ((b(((b((DAT_0012f078) < (f.fVar71))) != 0) && ((b(((b(((b((kotlin.math.abs(f.fVar47)) < (0.6))) != 0) && ((b((f.fVar83) < (8.0))) != 0))) != 0) && ((b((5.6) < (f.dVar75))) != 0))) != 0))) != 0) 4425 else 4403
        }
        4427 -> {
            f.dVar75 = f.fVar61
            4426
        }
        4428 -> {
            52
        }
        4429 -> {
            if ((b(((b(((b(((b((DAT_0012f010) <= (f.fVar47))) != 0) || ((b(((b((f.fVar83) <= (6.6))) != 0) || ((b((f.fVar79) <= (f.fVar76))) != 0))) != 0))) != 0) || ((b((6.0) <= (f.fVar76))) != 0))) != 0) || ((run { run { f.fVar67 = f32(readF32(f.param_1.plus(0x1b0))); f32(readF32(f.param_1.plus(0x1b0))) }; b(((b((f.fVar67) <= (66.0))) != 0) || ((b((10.0) <= (readF32(f.param_1.plus(0x250))))) != 0)) }) != 0))) != 0) 4428 else 4427
        }
        4430 -> {
            f.fVar47 = f32(f32((f.fVar76) - (f.fVar71)))
            4429
        }
        4431 -> {
            f.fVar71 = f32(readF32(f.param_1.plus(0x194)))
            4430
        }
        4432 -> {
            52
        }
        4433 -> {
            if ((b(((b((2.0) <= (f32((f.fVar83) - (readF32(f.param_1.plus(600))))))) != 0) || ((b((5.5) <= (f32((readF32(f.param_1.plus(0x174))) - (f.fVar76))))) != 0))) != 0) 4432 else 4431
        }
        4434 -> {
            f.fVar83 = f32(readF32(f.param_1.plus(0x254)))
            4433
        }
        4435 -> {
            f.fVar42 = f32(f.param_12)
            88
        }
        4436 -> {
            f.fVar37 = f32(f.fVar26)
            4435
        }
        4437 -> {
            writeF32(f.pjVar2, f32(f.fVar26))
            4436
        }
        4438 -> {
            writeI32(f.pjVar4, 1)
            4437
        }
        4439 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4438
        }
        4440 -> {
            f.fVar26 = f32(f32(((f.dVar38) * (DAT_0012ee78))))
            4439
        }
        4441 -> {
            89
        }
        4442 -> {
            f.fVar42 = f32(f.param_12)
            4441
        }
        4443 -> {
            f.iVar20 = 0
            4442
        }
        4444 -> {
            88
        }
        4445 -> {
            f.fVar42 = f32(f.param_12)
            4444
        }
        4446 -> {
            f.fVar37 = f32(f.fVar26)
            4445
        }
        4447 -> {
            writeF32(f.pjVar2, f32(f.fVar26))
            4446
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep139(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4448 -> {
            writeI32(f.pjVar4, 1)
            4447
        }
        4449 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4448
        }
        4450 -> {
            f.fVar26 = f32(((f.fVar37) + (((((f.fVar67) + (-(6.0)))) / (f.fVar67)))))
            4449
        }
        4451 -> {
            78
        }
        4452 -> {
            if ((b((f.dVar75) < (DAT_0012f160))) != 0) 4451 else 4450
        }
        4453 -> {
            f.fVar26 = f32(f32(((((((f.dVar75) + (f.dVar29))) / (f.dVar75))) + (f.dVar38))))
            4449
        }
        4454 -> {
            f.dVar29 = -(5.5)
            78
        }
        4455 -> {
            if ((b((f.fVar67) < (6.5))) != 0) 4454 else 78
        }
        4456 -> {
            if ((b((9.0) <= (f.fVar71))) != 0) 4452 else 4455
        }
        4457 -> {
            f.dVar29 = DAT_0012f168
            4456
        }
        4458 -> {
            77
        }
        4459 -> {
            if ((b(((b(((b(((b((f.dVar51) <= (DAT_0012ef60))) != 0) && ((b((f.fVar47) <= (8.5))) != 0))) != 0) || ((b((f.fVar67) <= (6.0))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x298))) <= (DAT_0012f030))) != 0) || ((b((13.0) <= (readF32(f.param_1.plus(0x250))))) != 0))) != 0))) != 0) 4458 else 4457
        }
        4460 -> {
            88
        }
        4461 -> {
            f.fVar42 = f32(f.param_12)
            4460
        }
        4462 -> {
            f.fVar37 = f32(f.fVar26)
            4461
        }
        4463 -> {
            writeI32(f.pjVar4, 1)
            4462
        }
        4464 -> {
            writeF32(f.pjVar2, f32(f.fVar26))
            4463
        }
        4465 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4464
        }
        4466 -> {
            f.fVar26 = f32(f32(((((((f.dVar75) + (f.dVar29))) / (f.dVar75))) + (f.dVar38))))
            4465
        }
        4467 -> {
            f.dVar29 = -(6.3)
            4466
        }
        4468 -> {
            f.dVar29 = -(6.6)
            4466
        }
        4469 -> {
            if ((b((f.dVar75) <= (6.8))) != 0) 4467 else 4468
        }
        4470 -> {
            f.fVar26 = f32(((f.fVar37) + (((((f.fVar67) + (-(7.0)))) / (f.fVar67)))))
            4465
        }
        4471 -> {
            if ((b((f.fVar67) <= (7.0))) != 0) 4469 else 4470
        }
        4472 -> {
            if ((b(((b(((b((DAT_0012ef60) < (f.dVar51))) != 0) && ((b((6.5) < (f.fVar67))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x1b0))) < (60.0))) != 0))) != 0) 4471 else 4459
        }
        4473 -> {
            82
        }
        4474 -> {
            70
        }
        4475 -> {
            f.dVar36 = DAT_0012f158
            4474
        }
        4476 -> {
            if ((b((f.fVar67) <= (5.5))) != 0) 4475 else 4474
        }
        4477 -> {
            f.dVar36 = -(5.5)
            4476
        }
        4478 -> {
            66
        }
        4479 -> {
            f.dVar36 = ((f.dVar75) + (-(5.5)))
            4478
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep140(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4480 -> {
            if ((b(((b((5.5) < (f.fVar67))) != 0) && ((b(((b((DAT_0012f0b0) < (f.dVar39))) != 0) || ((b((48.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0))) != 0) 4479 else 4477
        }
        4481 -> {
            if ((b(((b(((b(((b(((b((DAT_0012ee80) < (f.dVar51))) != 0) && ((b((DAT_0012f150) < (f.dVar75))) != 0))) != 0) && ((b((f.fVar67) < (6.0))) != 0))) != 0) && ((b(((b((7.0) < (readF32(f.param_1.plus(0x1f8))))) != 0) && ((b((f.fVar71) < (8.0))) != 0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x250))) < (10.0))) != 0))) != 0) 4480 else 4473
        }
        4482 -> {
            88
        }
        4483 -> {
            f.fVar42 = f32(f.param_12)
            4482
        }
        4484 -> {
            f.fVar37 = f32(f.fVar26)
            4483
        }
        4485 -> {
            writeI32(f.pjVar4, 1)
            4484
        }
        4486 -> {
            writeF32(f.pjVar2, f32(f.fVar26))
            4485
        }
        4487 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4486
        }
        4488 -> {
            f.fVar26 = f32(f32(((((((f.dVar29) + (f.dVar75))) / (f.dVar75))) + (f.dVar38))))
            4487
        }
        4489 -> {
            f.dVar29 = -(6.5)
            4488
        }
        4490 -> {
            if ((b((f.fVar67) <= (7.0))) != 0) 4489 else 4488
        }
        4491 -> {
            f.dVar29 = -(6.8)
            4490
        }
        4492 -> {
            if ((b(((b(((b((1.0) < (f.fVar79))) != 0) || ((b((8.5) < (f.fVar47))) != 0))) != 0) && ((b(((b((f.fVar71) < (11.0))) != 0) && ((b((6.5) < (f.fVar67))) != 0))) != 0))) != 0) 4491 else 4481
        }
        4493 -> {
            83
        }
        4494 -> {
            f.dVar30 = ((((f.dVar75) + (-(7.3)))) / (f.dVar75))
            4493
        }
        4495 -> {
            if ((b(((b(((b(((b((1.0) < (f.fVar79))) != 0) || ((b((8.5) < (f.fVar47))) != 0))) != 0) && ((b((f.fVar71) < (11.5))) != 0))) != 0) && ((b((7.5) < (f.fVar67))) != 0))) != 0) 4494 else 4492
        }
        4496 -> {
            if ((b((10.0) <= (f.fVar71))) != 0) 77 else 4472
        }
        4497 -> {
            68
        }
        4498 -> {
            f.dVar29 = -(5.8)
            4497
        }
        4499 -> {
            if ((b((8.5) <= (f.fVar71))) != 0) 4498 else 4497
        }
        4500 -> {
            f.dVar29 = -(5.5)
            4499
        }
        4501 -> {
            if ((b(((b(((b((1.0) < (f.fVar79))) != 0) && ((b((f.fVar71) < (9.0))) != 0))) != 0) && ((b(((b((6.0) < (f.fVar67))) != 0) && ((b(((b((readF32(f.param_1.plus(0x1b0))) < (60.0))) != 0) && ((b((readF32(f.param_1.plus(0x250))) < (13.0))) != 0))) != 0))) != 0))) != 0) 4500 else 4496
        }
        4502 -> {
            82
        }
        4503 -> {
            76
        }
        4504 -> {
            if ((b((f.fVar67) <= (6.0))) != 0) 4503 else 4502
        }
        4505 -> {
            67
        }
        4506 -> {
            75
        }
        4507 -> {
            f.dVar29 = -(5.5)
            4506
        }
        4508 -> {
            74
        }
        4509 -> {
            if ((b((0.3) <= (readF32(f.param_1.plus(0x26c))))) != 0) 4508 else 4507
        }
        4510 -> {
            73
        }
        4511 -> {
            if ((b(((b(((b(((b((2.0) < (f.fVar79))) != 0) && ((b((f.dVar30) < (DAT_0012f170))) != 0))) != 0) && ((b((8.0) < (f.fVar47))) != 0))) != 0) && ((b((8.0) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) 4510 else 4509
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep141(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4512 -> {
            if ((b((5.5) < (f.fVar67))) != 0) 4511 else 4505
        }
        4513 -> {
            if ((b(((b(((b((2.0) <= (f.fVar79))) != 0) || ((b(((b((f.dVar29) <= (8.2))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (8.2))) != 0))) != 0))) != 0) && ((b(((b((DAT_0012f0b0) <= (f.dVar29))) != 0) || ((b(((b((3.5) <= (readF32(f.param_1.plus(0x298))))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (39.0))) != 0))) != 0))) != 0))) != 0) 4512 else 4502
        }
        4514 -> {
            if ((b(((b((f.fVar67) <= (6.0))) != 0) && ((b(((b((f.dVar36) <= (-(0.35)))) != 0) || ((b((readF32(f.param_1.plus(0x240))) <= (readF32(f.param_1.plus(0x23c))))) != 0))) != 0))) != 0) 76 else 4502
        }
        4515 -> {
            if ((b((((f.param_14) - (readI32(f.param_1.plus(0x24c))))) < (0x241))) != 0) 4504 else 4514
        }
        4516 -> {
            if ((b((f.fVar67) <= (7.0))) != 0) 4515 else 4502
        }
        4517 -> {
            if ((b(((b(((b(((b((DAT_0012ee90) < (f.dVar51))) != 0) && ((b(((b((f.dVar36) < (DAT_0012f148))) != 0) || ((b((kotlin.math.abs(f.fVar42)) < (readF32(f.param_1.plus(0x26c))))) != 0))) != 0))) != 0) && ((b((5.1) < (f.dVar75))) != 0))) != 0) && ((b((2.9) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0) 4516 else 4501
        }
        4518 -> {
            85
        }
        4519 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4518
        }
        4520 -> {
            f.fVar26 = f32(f32(((((((f.dVar75) + (DAT_0012f158))) / (f.dVar75))) + (f.dVar38))))
            4519
        }
        4521 -> {
            f.fVar26 = f32(((f.fVar37) + (((((f.fVar67) + (-(5.0)))) / (f.fVar67)))))
            4519
        }
        4522 -> {
            if ((b(((b((f.dVar30) <= (3.3))) != 0) || ((b((54.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) 4520 else 4521
        }
        4523 -> {
            if ((b(((b(((b((f.dVar39) < (DAT_0012f140))) != 0) && ((b((DAT_0012ee80) < (f.dVar51))) != 0))) != 0) && ((b(((b((5.1) < (f.dVar75))) != 0) && ((b((readF32(f.param_1.plus(0x250))) < (10.0))) != 0))) != 0))) != 0) 4522 else 4517
        }
        4524 -> {
            82
        }
        4525 -> {
            61
        }
        4526 -> {
            f.dVar36 = ((((f.dVar75) + (f.dVar29))) / (f.dVar75))
            4525
        }
        4527 -> {
            f.dVar29 = -(5.3)
            75
        }
        4528 -> {
            f.dVar29 = -(5.6)
            75
        }
        4529 -> {
            if ((b((f.dVar75) <= (5.6))) != 0) 74 else 4528
        }
        4530 -> {
            62
        }
        4531 -> {
            f.fVar37 = f32(((f.fVar37) + (((((f.fVar67) + (-(5.0)))) / (f.fVar67)))))
            4530
        }
        4532 -> {
            if ((b((readF32(f.param_1.plus(0x2c))) <= (60.0))) != 0) 73 else 4529
        }
        4533 -> {
            if ((b(((b(((b(((b((-(0.3)) <= (f.dVar36))) != 0) || ((b((0.3) <= (readF32(f.param_1.plus(0x26c))))) != 0))) != 0) || ((b((DAT_0012f178) <= (f32((f.fVar42) + (readF32(f.param_1.plus(0x26c))))))) != 0))) != 0) && ((b(((b((3.9) <= (readF32(f.param_1.plus(0x298))))) != 0) && ((b(((b(((b((f.fVar76) <= (10.5))) != 0) || ((b((f.fVar83) <= (60.0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (6.5))) != 0))) != 0))) != 0))) != 0) 4532 else 4524
        }
        4534 -> {
            50
        }
        4535 -> {
            writeF32(f.pjVar3, f32(f.fVar37))
            4534
        }
        4536 -> {
            f.fVar37 = f32(f32(((((((f.dVar75) + (f.dVar29))) / (f.dVar75))) + (f.dVar38))))
            72
        }
        4537 -> {
            f.dVar29 = -(5.8)
            71
        }
        4538 -> {
            69
        }
        4539 -> {
            f.fVar42 = f32(-(6.0))
            4538
        }
        4540 -> {
            if ((b(((b((8.5) <= (f.fVar71))) != 0) || ((b((6.5) <= (f.fVar67))) != 0))) != 0) 4539 else 4537
        }
        4541 -> {
            if ((b((6.0) < (f.fVar67))) != 0) 4540 else 4533
        }
        4542 -> {
            if ((b(((b(((b((f.fVar83) <= (60.0))) != 0) || ((b((f.fVar76) <= (11.0))) != 0))) != 0) || ((b(((b((f.fVar47) <= (6.5))) != 0) && ((b((readF32(f.param_1.plus(0x1f8))) <= (6.5))) != 0))) != 0))) != 0) 4541 else 4524
        }
        4543 -> {
            if ((b(((b(((b(((b(((b((f.dVar39) < (DAT_0012f0b0))) != 0) && ((b((5.3) < (f.dVar75))) != 0))) != 0) && ((b((f.fVar47) < (8.5))) != 0))) != 0) && ((run { run { f.fVar83 = f32(readF32(f.param_1.plus(0x1b0))); f32(readF32(f.param_1.plus(0x1b0))) }; b(((b((48.0) < (f.fVar83))) != 0) && ((b((f32((f32((f.fVar71) - (f.fVar61))) / (f.fVar76))) < (DAT_0012ee90))) != 0)) }) != 0))) != 0) && ((run { run { f.fVar76 = f32(readF32(f.param_1.plus(0x250))); f32(readF32(f.param_1.plus(0x250))) }; b((f.fVar76) < (14.0)) }) != 0))) != 0) 4542 else 4523
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep142(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4544 -> {
            66
        }
        4545 -> {
            f.dVar36 = ((f.dVar36) + (f.dVar75))
            4544
        }
        4546 -> {
            f.dVar36 = -(5.0)
            70
        }
        4547 -> {
            if ((b((DAT_0012ef68) <= (f.fVar42))) != 0) 4546 else 70
        }
        4548 -> {
            f.dVar36 = DAT_0012f180
            4547
        }
        4549 -> {
            f.fVar34 = f32(0.5)
            4548
        }
        4550 -> {
            82
        }
        4551 -> {
            if ((b(((b((f.dVar51) < (DAT_0012ef60))) != 0) || ((run { run { f.fVar42 = f32(readF32(f.param_1.plus(0x1f8))); f32(readF32(f.param_1.plus(0x1f8))) }; b((f.fVar42) < (7.0)) }) != 0))) != 0) 4550 else 4549
        }
        4552 -> {
            f.fVar34 = f32(0.5)
            4551
        }
        4553 -> {
            f.fVar42 = f32(readF32(f.param_1.plus(0x1f8)))
            4549
        }
        4554 -> {
            if ((b((f.dVar30) < (DAT_0012f078))) != 0) 4552 else 4553
        }
        4555 -> {
            49
        }
        4556 -> {
            if ((b(((b((f.fVar71) < (6.5))) != 0) && ((run { run { f.dVar29 = DAT_0012f0a8; DAT_0012f0a8 }; b((72.0) < (readF32(f.param_1.plus(0x1b0)))) }) != 0))) != 0) 4555 else 4554
        }
        4557 -> {
            72
        }
        4558 -> {
            f.fVar37 = f32(f32((f.fVar37) + (f32((f32((f.fVar67) + (f.fVar42))) / (f.fVar67)))))
            4557
        }
        4559 -> {
            f.fVar42 = f32(-(5.0))
            69
        }
        4560 -> {
            71
        }
        4561 -> {
            f.dVar29 = -(5.5)
            4560
        }
        4562 -> {
            if ((b(((b(((b((8.0) <= (f.fVar71))) != 0) && ((b((DAT_0012f188) <= (f.dVar36))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x26c))) <= (DAT_0012f190))) != 0))) != 0) 4561 else 4559
        }
        4563 -> {
            if ((b((5.5) < (f.fVar67))) != 0) 4562 else 4556
        }
        4564 -> {
            82
        }
        4565 -> {
            if ((b(((b(((b((0.85) < (f.dVar51))) != 0) && ((b((10.0) < (readF32(f.param_1.plus(0x250))))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x19c))) < (3.5))) != 0))) != 0) 4564 else 4563
        }
        4566 -> {
            48
        }
        4567 -> {
            writeI32(f.pjVar4, 1)
            4566
        }
        4568 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4567
        }
        4569 -> {
            f.fVar26 = f32(f32(((((((f.dVar75) + (f.dVar29))) / (f.dVar75))) + (f.dVar38))))
            4568
        }
        4570 -> {
            f.dVar29 = -(5.8)
            68
        }
        4571 -> {
            if ((b((6.0) < (f.fVar67))) != 0) 4570 else 4565
        }
        4572 -> {
            if ((b(((b(((b((f.dVar39) < (7.8))) != 0) && ((b((5.1) < (f.dVar75))) != 0))) != 0) && ((b(((b(((b((f.fVar47) < (8.0))) != 0) && ((b((48.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) && ((b(((b(((b((f.fVar76) < (DAT_0012ef70))) != 0) || ((b((f32((f32((f.fVar71) - (f.fVar61))) / (f.fVar76))) < (DAT_0012ee90))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x250))) < (11.0))) != 0))) != 0))) != 0))) != 0) 4571 else 4543
        }
        4573 -> {
            f.fVar76 = f32(f32((f.fVar61) - (f.fVar67)))
            4572
        }
        4574 -> {
            f.dVar39 = f.fVar71
            4573
        }
        4575 -> {
            84
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep143(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4576 -> {
            f.fVar83 = f32(((((f.fVar67) + (-(5.0)))) / (f.fVar67)))
            4575
        }
        4577 -> {
            82
        }
        4578 -> {
            if ((b(((b(((b(((b((f.fVar67) <= (5.0))) != 0) || ((b((f.fVar67) <= (5.5))) != 0))) != 0) || ((b((2.3) <= (f.fVar80))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.5))) != 0))) != 0) 4577 else 67
        }
        4579 -> {
            59
        }
        4580 -> {
            f.fVar26 = f32(f32(((((((f.dVar75) + (-(5.6)))) / (f.dVar75))) + (f.dVar38))))
            4579
        }
        4581 -> {
            f.fVar26 = f32(((f.fVar37) + (((((f.fVar67) + (-(6.0)))) / (f.fVar67)))))
            4579
        }
        4582 -> {
            if ((b((f.dVar75) <= (6.3))) != 0) 4580 else 4581
        }
        4583 -> {
            if ((b((6.0) < (f.fVar67))) != 0) 4582 else 4578
        }
        4584 -> {
            66
        }
        4585 -> {
            f.dVar36 = ((f.dVar75) + (-(6.5)))
            4584
        }
        4586 -> {
            if ((b((7.0) < (f.fVar67))) != 0) 4585 else 4583
        }
        4587 -> {
            if ((b(((b((f.fVar71) < (10.0))) != 0) && ((b((f.dVar36) < (DAT_0012f138))) != 0))) != 0) 4586 else 4574
        }
        4588 -> {
            if ((b(((b((f.param_12) <= (13.5))) != 0) || ((b(((b((0.6) <= (f.fVar70))) != 0) && ((b((0.6) <= (f.fVar31))) != 0))) != 0))) != 0) 4587 else 82
        }
        4589 -> {
            79
        }
        4590 -> {
            if ((b(((b((f.fVar83) < (4.5))) != 0) && ((run { run { f.dVar39 = DAT_0012f198; DAT_0012f198 }; b((3.9) < (f.dVar30)) }) != 0))) != 0) 4589 else 82
        }
        4591 -> {
            if ((b(((b(((b((DAT_0012f0d0) <= (f.dVar36))) != 0) || ((b((kotlin.math.abs(f.fVar42)) <= (readF32(f.param_1.plus(0x26c))))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x26c))) <= (DAT_0012ef38))) != 0))) != 0) 4588 else 4590
        }
        4592 -> {
            f.dVar36 = f.fVar42
            4591
        }
        4593 -> {
            f.fVar42 = f32(readF32(f.param_1.plus(0x270)))
            4592
        }
        4594 -> {
            80
        }
        4595 -> {
            f.dVar39 = ((f.dVar30) + (f.dVar39))
            4594
        }
        4596 -> {
            if ((b(((b((DAT_0012f078) < (f.dVar30))) != 0) && ((b(((b(((b((f.dVar30) < (5.3))) != 0) && ((b((DAT_0012f010) < (f.dVar45))) != 0))) != 0) && ((b((1.0) < (f32((f.fVar67) - (f.fVar83))))) != 0))) != 0))) != 0) 79 else 82
        }
        4597 -> {
            if ((b(((b(((b((f.fVar76) <= (5.5))) != 0) || ((b((10.5) <= (readF32(f.param_1.plus(0x174))))) != 0))) != 0) || ((b(((b((5.5) <= (f32((readF32(f.param_1.plus(0x174))) - (f.fVar83))))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (66.0))) != 0))) != 0))) != 0) 4593 else 4596
        }
        4598 -> {
            81
        }
        4599 -> {
            f.dVar36 = ((f.dVar36) / (f.dVar75))
            4598
        }
        4600 -> {
            f.dVar36 = ((f.dVar75) + (DAT_0012f0a8))
            66
        }
        4601 -> {
            if ((b(((b((5.0) < (f.fVar67))) != 0) && ((b(((b(((b(((b((f.fVar80) < (1.5))) != 0) && ((b((3.9) < (readF32(f.param_1.plus(0x298))))) != 0))) != 0) && ((b((f.fVar71) < (7.0))) != 0))) != 0) && ((b((60.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0))) != 0) 4600 else 4597
        }
        4602 -> {
            54
        }
        4603 -> {
            f.dVar38 = ((f.dVar36) + (f.dVar38))
            4602
        }
        4604 -> {
            f.dVar36 = ((f.dVar39) / (f.dVar30))
            81
        }
        4605 -> {
            f.dVar39 = ((f.dVar30) + (-(4.5)))
            80
        }
        4606 -> {
            if ((b(((b(((b((4.8) <= (f.dVar30))) != 0) || ((b((readF32(f.param_1.plus(0x2c))) <= (48.0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x250))) <= (10.0))) != 0))) != 0) 4605 else 82
        }
        4607 -> {
            if ((b(((b(((b((1.0) <= (kotlin.math.abs(f.fVar42)))) != 0) || ((b(((b(((b((2.0) <= (f.fVar80))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (72.0))) != 0))) != 0) || ((b((8.0) <= (f32((readF32(f.param_1.plus(0x174))) - (f.fVar76))))) != 0))) != 0))) != 0) || ((b(((b(((b(((b((f.fVar83) <= (4.5))) != 0) || ((b((DAT_0012f130) <= (f.fVar80))) != 0))) != 0) || ((b((f.dVar75) <= (5.3))) != 0))) != 0) || ((b(((b((60.0) <= (readF32(f.param_1.plus(0x2c))))) != 0) || ((b((13.0) <= (readF32(f.param_1.plus(0x250))))) != 0))) != 0))) != 0))) != 0) 4601 else 4606
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep144(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4608 -> {
            f.dVar75 = f.fVar67
            4607
        }
        4609 -> {
            f.fVar80 = f32(f32((f.fVar71) - (f.fVar67)))
            4608
        }
        4610 -> {
            f.fVar67 = f32(readF32(f.param_1.plus(600)))
            4609
        }
        4611 -> {
            81
        }
        4612 -> {
            f.dVar36 = ((((f.dVar36) + (DAT_0012f0a8))) / (f.dVar36))
            4611
        }
        4613 -> {
            if ((b(((b(((b((5.5) <= (f.fVar67))) != 0) || ((b((84.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x250))) <= (10.0))) != 0) || ((b((4.5) <= (readF32(f.param_1.plus(0x298))))) != 0))) != 0))) != 0) 4612 else 82
        }
        4614 -> {
            79
        }
        4615 -> {
            82
        }
        4616 -> {
            if ((b(((b(((b(((b((f.dVar30) <= (DAT_0012f078))) != 0) || ((b((5.3) <= (f.dVar30))) != 0))) != 0) || ((b((f.dVar45) <= (DAT_0012f010))) != 0))) != 0) || ((b((f32((f.fVar67) - (f.fVar83))) <= (1.0))) != 0))) != 0) 4615 else 4614
        }
        4617 -> {
            86
        }
        4618 -> {
            f.dVar75 = -(4.3)
            4617
        }
        4619 -> {
            if ((b((readF32(f.param_1.plus(0x2c))) < (60.0))) != 0) 4618 else 4616
        }
        4620 -> {
            82
        }
        4621 -> {
            if ((b(((b((f.dVar30) < (4.3))) != 0) || ((b((9.0) < (f32((readF32(f.param_1.plus(0x174))) - (f.fVar76))))) != 0))) != 0) 4620 else 4619
        }
        4622 -> {
            if ((b(((b((f.dVar36) <= (DAT_0012f150))) != 0) || ((b((DAT_0012ee90) <= (f32((f.fVar71) - (f.fVar67))))) != 0))) != 0) 4621 else 4613
        }
        4623 -> {
            88
        }
        4624 -> {
            f.fVar42 = f32(f.param_12)
            4623
        }
        4625 -> {
            f.fVar26 = f32(f.fVar37)
            4624
        }
        4626 -> {
            writeF32(f.pjVar2, f32(f.fVar37))
            4625
        }
        4627 -> {
            writeI32(f.pjVar4, 1)
            4626
        }
        4628 -> {
            writeF32(f.pjVar3, f32(f.fVar37))
            4627
        }
        4629 -> {
            f.fVar37 = f32(f32(((((((f.dVar30) + (-(3.5)))) / (f.dVar30))) + (f.dVar38))))
            4628
        }
        4630 -> {
            writeF32(f.pjVar2, f32(f32(((((((f.dVar30) + (-(3.3)))) / (f.dVar30))) + (f.dVar38)))))
            4627
        }
        4631 -> {
            if ((b((f.fVar79) <= (1.0))) != 0) 4629 else 4630
        }
        4632 -> {
            if ((b(((b(((b((3.5) < (f.fVar83))) != 0) && ((b((f.dVar30) < (4.3))) != 0))) != 0) && ((b((DAT_0012f150) < (f.dVar36))) != 0))) != 0) 4631 else 4622
        }
        4633 -> {
            f.dVar36 = f.fVar67
            4632
        }
        4634 -> {
            65
        }
        4635 -> {
            if ((b(((b(((b(((b((3.0) <= (f32((f.fVar71) - (f.fVar67))))) != 0) || ((b(((b((7.8) <= (f.dVar29))) != 0) && ((b((7.8) <= (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0))) != 0) || ((b((f.fVar71) <= (6.5))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x174))) <= (7.8))) != 0) || ((b((11.0) <= (readF32(f.param_1.plus(0x250))))) != 0))) != 0))) != 0) 4634 else 4633
        }
        4636 -> {
            f.fVar67 = f32(readF32(f.param_1.plus(600)))
            4635
        }
        4637 -> {
            if ((b(((b(((b((0.6) <= (f.dVar45))) != 0) || ((b((0.7) <= (kotlin.math.abs(f.fVar42)))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (66.0))) != 0))) != 0) 65 else 4636
        }
        4638 -> {
            f.dVar39 = DAT_0012f0a8
            4637
        }
        4639 -> {
            f.dVar45 = f32((f.fVar76) - (f.fVar83))
            4638
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep145(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4640 -> {
            51
        }
        4641 -> {
            writeF32(f.pjVar2, f32(f.fVar37))
            4640
        }
        4642 -> {
            writeI32(f.pjVar4, 1)
            63
        }
        4643 -> {
            writeF32(f.pjVar3, f32(f.fVar37))
            4642
        }
        4644 -> {
            f.fVar37 = f32(f32(((f.dVar36) + (f.dVar38))))
            62
        }
        4645 -> {
            f.dVar36 = ((((f.dVar36) + (f.dVar75))) / (f.dVar36))
            61
        }
        4646 -> {
            f.dVar75 = -(5.5)
            60
        }
        4647 -> {
            if ((b((5.5) <= (f.fVar67))) != 0) 4646 else 60
        }
        4648 -> {
            f.dVar75 = DAT_0012f158
            4647
        }
        4649 -> {
            f.fVar37 = f32(((f.fVar37) + (((((f.fVar67) + (-(5.0)))) / (f.fVar67)))))
            62
        }
        4650 -> {
            60
        }
        4651 -> {
            f.dVar75 = -(5.3)
            4650
        }
        4652 -> {
            if ((b((5.5) <= (f.fVar67))) != 0) 4651 else 4649
        }
        4653 -> {
            if ((b((60.0) < (readF32(f.param_1.plus(0x2c))))) != 0) 4648 else 4652
        }
        4654 -> {
            82
        }
        4655 -> {
            if ((b(((b(((b(((b(((b(((b((f.fVar47) <= (6.0))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (6.0))) != 0))) != 0) || ((b((f.dVar36) <= (5.3))) != 0))) != 0) || ((b((DAT_0012ee90) <= (f32((f.fVar71) - (f.fVar67))))) != 0))) != 0) || ((b(((b(((b((0.85) < (f.dVar51))) != 0) && ((b((11.0) < (f.fVar80))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x19c))) < (3.5))) != 0))) != 0))) != 0) || ((b(((b(((b((60.0) < (f.fVar42))) != 0) && ((b((10.5) < (f.fVar80))) != 0))) != 0) && ((b((6.5) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0))) != 0) 4654 else 4653
        }
        4656 -> {
            58
        }
        4657 -> {
            f.dVar75 = -(4.5)
            4656
        }
        4658 -> {
            57
        }
        4659 -> {
            if ((b((DAT_0012f150) < (f.dVar36))) != 0) 4658 else 4657
        }
        4660 -> {
            if ((b((f.fVar80) < (10.0))) != 0) 4659 else 4655
        }
        4661 -> {
            81
        }
        4662 -> {
            f.dVar36 = ((((ARR_0012f2c8[b((f.fVar67) < (5.5))]) + (f.dVar36))) / (f.dVar36))
            4661
        }
        4663 -> {
            82
        }
        4664 -> {
            if ((b(((b((10.5) < (f.fVar80))) != 0) && ((b((6.5) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) 4663 else 4662
        }
        4665 -> {
            if ((b(((b(((b((f32((f.fVar71) - (f.fVar67))) < (DAT_0012f070))) != 0) && ((b((72.0) < (f.fVar42))) != 0))) != 0) && ((b(((b((f32((f.fVar61) - (f.fVar67))) < (1.0))) != 0) && ((b((readF32(f.param_1.plus(0x2c))) < (60.0))) != 0))) != 0))) != 0) 4664 else 4660
        }
        4666 -> {
            88
        }
        4667 -> {
            f.fVar42 = f32(f.param_12)
            4666
        }
        4668 -> {
            f.fVar37 = f32(f.fVar26)
            4667
        }
        4669 -> {
            writeF32(f.pjVar2, f32(f.fVar26))
            4668
        }
        4670 -> {
            writeI32(f.pjVar4, 1)
            4669
        }
        4671 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4670
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep146(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4672 -> {
            f.fVar26 = f32(((f.fVar37) + (((((f.fVar67) + (-(5.0)))) / (f.fVar67)))))
            59
        }
        4673 -> {
            f.fVar26 = f32(f32(((((((f.dVar36) + (f.dVar75))) / (f.dVar36))) + (f.dVar38))))
            59
        }
        4674 -> {
            f.dVar75 = -(5.3)
            58
        }
        4675 -> {
            if ((b(((b(((b((f.fVar47) <= (6.0))) != 0) || ((b((f.fVar67) <= (5.5))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x174))) <= (10.0))) != 0))) != 0) 57 else 4674
        }
        4676 -> {
            if ((b(((b((5.0) < (f.fVar67))) != 0) && ((b((f.fVar42) < (60.0))) != 0))) != 0) 4675 else 4665
        }
        4677 -> {
            f.fVar42 = f32(readF32(f.param_1.plus(0x1b0)))
            4676
        }
        4678 -> {
            64
        }
        4679 -> {
            if ((b(((b((f.dVar36) <= (DAT_0012f078))) != 0) || ((b(((b((readF32(f.param_1.plus(0x298))) <= (4.3))) != 0) || ((run { run { f.fVar80 = f32(readF32(f.param_1.plus(0x250))); f32(readF32(f.param_1.plus(0x250))) }; b((13.0) <= (f.fVar80)) }) != 0))) != 0))) != 0) 4678 else 4677
        }
        4680 -> {
            f.dVar36 = f.fVar67
            4679
        }
        4681 -> {
            f.fVar67 = f32(readF32(f.param_1.plus(600)))
            4680
        }
        4682 -> {
            if ((b(((b((f.fVar71) < (8.0))) != 0) && ((b((4.5) < (f.fVar76))) != 0))) != 0) 4681 else 64
        }
        4683 -> {
            f.fVar71 = f32(readF32(f.param_1.plus(0x254)))
            4682
        }
        4684 -> {
            87
        }
        4685 -> {
            writeI32(f.pjVar4, 1)
            4684
        }
        4686 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4685
        }
        4687 -> {
            f.fVar26 = f32(f32(f.dVar38))
            55
        }
        4688 -> {
            f.dVar38 = ((f.dVar38) * (DAT_0012ee78))
            54
        }
        4689 -> {
            82
        }
        4690 -> {
            if ((b(((b(((b(((b((f.fVar67) < (3.9))) != 0) && ((b(((b((f.dVar75) < (7.8))) != 0) && ((b(((b((8.5) < (f.fVar47))) != 0) || ((b((f.fVar67) < (3.0))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b(((b((f.fVar47) < (8.5))) != 0) || ((b((readF32(f.param_1.plus(0x298))) < (3.5))) != 0))) != 0) && ((b(((b((39.0) < (f.fVar71))) != 0) && ((b((f.fVar67) < (3.9))) != 0))) != 0))) != 0) || ((b(((b((8.2) < (f.dVar29))) != 0) && ((b(((b((8.2) < (f.dVar75))) != 0) && ((b((f.fVar79) < (2.0))) != 0))) != 0))) != 0))) != 0))) != 0) || ((b(((b((f.dVar30) < (DAT_0012f030))) != 0) && ((b(((b(((b((7.0) < (f.fVar47))) != 0) && ((b((7.0) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x298))) < (2.9))) != 0))) != 0))) != 0))) != 0) 4689 else 4688
        }
        4691 -> {
            82
        }
        4692 -> {
            if ((b(((b((f.fVar79) < (2.0))) != 0) && ((b(((b((39.0) < (f.fVar71))) != 0) && ((b((f.fVar67) < (3.9))) != 0))) != 0))) != 0) 4691 else 4690
        }
        4693 -> {
            56
        }
        4694 -> {
            if ((b(((b(((b((f.dVar75) <= (DAT_0012ef68))) != 0) || ((b(((b(((b((f.fVar83) <= (3.0))) != 0) || ((run { run { f.fVar71 = f32(readF32(f.param_1.plus(0x1b0))); f32(readF32(f.param_1.plus(0x1b0))) }; b((48.0) <= (f.fVar71)) }) != 0))) != 0) || ((b((DAT_0012f048) <= (f.dVar30))) != 0))) != 0))) != 0) || ((run { run { f.fVar67 = f32(readF32(f.param_1.plus(0x19c))); f32(readF32(f.param_1.plus(0x19c))) }; b(((b((f.fVar67) <= (2.4))) != 0) || ((b((f32((f.fVar76) - (f.fVar83))) <= (DAT_0012f040))) != 0)) }) != 0))) != 0) 4693 else 4692
        }
        4695 -> {
            f.dVar75 = readF32(f.param_1.plus(0x1f8))
            4694
        }
        4696 -> {
            if ((b(((b((DAT_0012ee88) < (f.dVar51))) != 0) && ((b((DAT_0012ef68) < (f.dVar29))) != 0))) != 0) 4695 else 56
        }
        4697 -> {
            f.dVar29 = f.fVar47
            4696
        }
        4698 -> {
            if ((b(((b(((b(((b(((b((f.fVar47) <= (8.5))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (8.5))) != 0))) != 0) || ((b(((b((f.dVar51) <= (DAT_0012ee88))) != 0) || ((b(((b((readF32(f.param_1.plus(600))) <= (7.8))) != 0) || ((b((f.fVar83) <= (6.0))) != 0))) != 0))) != 0))) != 0) || ((b(((b((72.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (3.9))) != 0))) != 0))) != 0) && ((b(((b(((b(((b(((b((f.fVar47) <= (7.5))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (7.5))) != 0))) != 0) || ((b((readF32(f.param_1.plus(600))) <= (8.0))) != 0))) != 0) || ((b(((b((f.fVar83) <= (9.0))) != 0) || ((b((42.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x298))) <= (4.5))) != 0))) != 0))) != 0) 4697 else 4440
        }
        4699 -> {
            f.fVar47 = f32(readF32(f.param_1.plus(0x1fc)))
            4698
        }
        4700 -> {
            f.fVar42 = f32(f.param_12)
            88
        }
        4701 -> {
            f.fVar37 = f32(f.fVar26)
            4700
        }
        4702 -> {
            writeF32(f.pjVar2, f32(f.fVar26))
            4701
        }
        4703 -> {
            writeI32(f.pjVar4, 1)
            4702
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep147(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4704 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4703
        }
        4705 -> {
            f.fVar26 = f32(f32(((f.dVar30) + (f.dVar38))))
            4704
        }
        4706 -> {
            f.dVar30 = ((((f.dVar30) + (-(3.9)))) / (f.dVar30))
            83
        }
        4707 -> {
            writeI32(f.pjVar4, 1)
            4702
        }
        4708 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            85
        }
        4709 -> {
            f.fVar26 = f32(f32(((((((f.dVar30) + (-(3.5)))) / (f.dVar30))) + (f.dVar38))))
            4708
        }
        4710 -> {
            55
        }
        4711 -> {
            f.fVar26 = f32(f32((f.fVar37) + (f.fVar83)))
            4710
        }
        4712 -> {
            f.fVar83 = f32(((((f.fVar83) + (-(3.0)))) / (f.fVar83)))
            84
        }
        4713 -> {
            82
        }
        4714 -> {
            if ((b((f.fVar83) <= (3.0))) != 0) 4713 else 4712
        }
        4715 -> {
            if ((b((f.fVar83) <= (3.5))) != 0) 4714 else 4709
        }
        4716 -> {
            if ((b((3.9) < (f.dVar30))) != 0) 4706 else 4715
        }
        4717 -> {
            53
        }
        4718 -> {
            if ((b(((b(((b(((b((84.0) <= (readF32(f.param_1.plus(0x2c))))) != 0) || ((b((readF32(f.param_1.plus(0x1fc))) <= (8.0))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x1f8))) <= (8.0))) != 0) || ((b(((b(((b((4.5) <= (f.fVar83))) != 0) || ((b((f.dVar30) <= (2.8))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x19c))) <= (DAT_0012ee90))) != 0))) != 0))) != 0))) != 0) || ((b((39.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) 4717 else 4716
        }
        4719 -> {
            f.fVar42 = f32(f.param_12)
            88
        }
        4720 -> {
            f.fVar37 = f32(f.fVar26)
            4719
        }
        4721 -> {
            writeF32(f.pjVar2, f32(f.fVar26))
            4720
        }
        4722 -> {
            writeI32(f.pjVar4, 1)
            87
        }
        4723 -> {
            writeF32(f.pjVar3, f32(f.fVar26))
            4722
        }
        4724 -> {
            f.fVar26 = f32(f32(((((((f.dVar30) + (f.dVar75))) / (f.dVar30))) + (f.dVar38))))
            4723
        }
        4725 -> {
            f.dVar75 = -(2.8)
            86
        }
        4726 -> {
            82
        }
        4727 -> {
            if ((b(((b((readF32(f.param_1.plus(0x1fc))) < (8.5))) != 0) && ((b((39.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) 4726 else 4725
        }
        4728 -> {
            if ((b(((b(((b(((b(((b((60.0) <= (readF32(f.param_1.plus(0x2c))))) != 0) || ((b((readF32(f.param_1.plus(0x1fc))) <= (7.8))) != 0))) != 0) || ((b((3.5) <= (f.fVar83))) != 0))) != 0) || ((b(((b((f.fVar83) <= (3.0))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (7.8))) != 0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x19c))) <= (2.8))) != 0))) != 0) 4718 else 4727
        }
        4729 -> {
            if ((b((f.dVar51) <= (DAT_0012f070))) != 0) 53 else 4728
        }
        4730 -> {
            f.dVar30 = f.fVar83
            4729
        }
        4731 -> {
            f.dVar51 = f.fVar79
            4730
        }
        4732 -> {
            f.fVar79 = f32(f32((f.fVar79) - (f.fVar83)))
            4731
        }
        4733 -> {
            f.fVar83 = f32(readF32(f.param_1.plus(0x194)))
            4732
        }
        4734 -> {
            if ((b((f.fVar42) < (1.0))) != 0) 4434 else 52
        }
        4735 -> {
            f.fVar42 = f32(f32((f.fVar79) - (f.fVar76)))
            4734
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep148(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4736 -> {
            f.dVar38 = f.fVar37
            4735
        }
        4737 -> {
            f.pjVar4 = f.param_1.plus(0x198)
            4736
        }
        4738 -> {
            f.fVar76 = f32(readF32(f.param_1.plus(0x178)))
            4737
        }
        4739 -> {
            f.fVar79 = f32(readF32(f.param_1.plus(0x160)))
            4738
        }
        4740 -> {
            82
        }
        4741 -> {
            if ((b(((b(((b((f.dVar28) <= (11.2))) != 0) && ((b((f.param_12) <= (10.5))) != 0))) != 0) || ((b((2) < (readI32(f.param_1.plus(0x234))))) != 0))) != 0) 4740 else 4739
        }
        4742 -> {
            f.fVar76 = f32(readF32(f.param_1.plus(0x270)))
            4364
        }
        4743 -> {
            f.fVar79 = f32(readF32(f.param_1.plus(0x26c)))
            4742
        }
        4744 -> {
            88
        }
        4745 -> {
            if ((b((f.iVar20) == (1))) != 0) 4744 else 89
        }
        4746 -> {
            if ((b(((b(((b((f.iVar5) == (0))) != 0) && ((b((f.iVar20) == (0))) != 0))) != 0) && ((b(uLt(((f.param_14) - (0x361)), 0x7e0))) != 0))) != 0) 4741 else 4745
        }
        4747 -> {
            f.iVar20 = readI32(f.param_1.plus(0x198))
            4746
        }
        4748 -> {
            f.iVar5 = readI32(f.param_1.plus(0x278))
            4747
        }
        4749 -> {
            f.pjVar3 = f.param_1.plus(0x230)
            4748
        }
        4750 -> {
            f.fVar26 = f32(f.fVar37)
            47
        }
        4751 -> {
            writeI32(f.param_1.plus(0x234), 1)
            4750
        }
        4752 -> {
            writeF32(f.param_1.plus(0x22c), f32(f.fVar37))
            4751
        }
        4753 -> {
            46
        }
        4754 -> {
            if ((b(((b(((b(((b((5.3) <= (f.fVar76))) != 0) || ((b((f.fVar79) <= (f.fVar34))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x250))) <= (10.0))) != 0))) != 0) && ((b(((b(((b((5.3) <= (f.fVar76))) != 0) || ((b((f.fVar79) <= (0.3))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x250))) <= (12.0))) != 0))) != 0))) != 0) 4753 else 4752
        }
        4755 -> {
            f.fVar79 = f32(f32((f.fVar76) + (f32((f32((readF32(f.param_1.plus(0x254))) - (f.fVar61))) - (f.fVar61)))))
            4754
        }
        4756 -> {
            f.fVar76 = f32(readF32(f.param_1.plus(600)))
            4755
        }
        4757 -> {
            47
        }
        4758 -> {
            if ((b(((b((3.0) <= (readF32(f.param_1.plus(0x194))))) != 0) || ((b((readF32(f.param_1.plus(0x1b0))) <= (66.0))) != 0))) != 0) 4757 else 4752
        }
        4759 -> {
            if ((b((readI32(f.param_1.plus(0x198))) == (0))) != 0) 4756 else 46
        }
        4760 -> {
            f.fVar26 = f32(f.fVar37)
            47
        }
        4761 -> {
            writeF32(f.pjVar2, f32(f.fVar37))
            4760
        }
        4762 -> {
            if ((b(((b((readF32(f.param_1.plus(0x1fc))) <= (8.5))) != 0) || ((b(((b((readF32(f.param_1.plus(0x1b0))) <= (72.0))) != 0) || ((b((readI32(f.param_1.plus(0x198))) != (0))) != 0))) != 0))) != 0) 4759 else 4761
        }
        4763 -> {
            if ((b(((b((f.fVar37) < (f.fVar26))) != 0) && ((b((readI32(f.param_1.plus(0x234))) < (2))) != 0))) != 0) 4762 else 47
        }
        4764 -> {
            f.pjVar2 = f.param_1.plus(0x22c)
            4763
        }
        4765 -> {
            f.fVar37 = f32(readF32(f.param_1.plus(0x230)))
            4764
        }
        4766 -> {
            f.fVar26 = f32(readF32(f.param_1.plus(0x22c)))
            4765
        }
        4767 -> {
            f.local_1a0 = f.param_1.plus(0x220)
            4766
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep149(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4768 -> {
            writeI32(f.param_1.plus(0x22c), readI32(f.param_1.plus(0x230)))
            45
        }
        4769 -> {
            if ((b((f.iVar5) < (1))) != 0) 12 else 45
        }
        4770 -> {
            if ((b((readI32(f.param_1.plus(0x198))) == (0))) != 0) 11 else 45
        }
        4771 -> {
            f.iVar5 = f.iVar24
            4770
        }
        4772 -> {
            21
        }
        4773 -> {
            if ((b((0xb3) < (f.param_14))) != 0) 4772 else 10
        }
        4774 -> {
            f.bVar16 = b((0) != 0)
            9
        }
        4775 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.fVar37) * (f.dVar38)))))
            8
        }
        4776 -> {
            f.dVar38 = DAT_0012eeb0
            7
        }
        4777 -> {
            f.bVar14 = b((1) != 0)
            4776
        }
        4778 -> {
            f.fVar37 = f32(readF32(f.param_1.plus(0x230)))
            4777
        }
        4779 -> {
            17
        }
        4780 -> {
            if ((b(((b((0x11f) < (f.param_14))) != 0) || ((b((f.iVar24) != (1))) != 0))) != 0) 4779 else 4778
        }
        4781 -> {
            f.bVar14 = b((b((f.param_14) < (0x120))) != 0)
            4780
        }
        4782 -> {
            f.bVar16 = b((b((f.iVar24) == (1))) != 0)
            4781
        }
        4783 -> {
            writeI32(f.param_1.plus(0x220), 1)
            6
        }
        4784 -> {
            f.iVar24 = 1
            4783
        }
        4785 -> {
            18
        }
        4786 -> {
            f.iVar24 = 0
            4785
        }
        4787 -> {
            f.bVar14 = b((b((f.param_14) < (0x120))) != 0)
            4786
        }
        4788 -> {
            writeI32(f.param_1.plus(0x22c), readI32(f.param_1.plus(0x230)))
            4787
        }
        4789 -> {
            writeI32(f.param_1.plus(0x220), 0)
            4788
        }
        4790 -> {
            6
        }
        4791 -> {
            f.iVar24 = readI32(f.param_1.plus(0x220))
            4790
        }
        4792 -> {
            if ((b(((b((1.0) < (f32((readF32(f.param_1.plus(0x1fc))) - (readF32(f.param_1.plus(0x1f8))))))) != 0) && ((b((readF32(f.param_1.plus(0x250))) < (16.0))) != 0))) != 0) 4791 else 4
        }
        4793 -> {
            6
        }
        4794 -> {
            15
        }
        4795 -> {
            if ((b((0x35f) < (f.param_14))) != 0) 4794 else 4793
        }
        4796 -> {
            4
        }
        4797 -> {
            if ((b(((b((f.iVar24) == (1))) != 0) && ((b((16.0) < (readF32(f.param_1.plus(0x250))))) != 0))) != 0) 4796 else 4795
        }
        4798 -> {
            f.iVar24 = readI32(f.param_1.plus(0x220))
            4797
        }
        4799 -> {
            if ((b((f.fVar37) <= (3.5))) != 0) 3 else 4792
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep150(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4800 -> {
            1
        }
        4801 -> {
            if ((b((0x240) < (f.param_14))) != 0) 4800 else 2
        }
        4802 -> {
            if ((b(((b(((b(((b((f.fVar25) <= (DAT_0012ee90))) != 0) || ((b((11.5) <= (f.param_12))) != 0))) != 0) || ((b((f.param_12) <= (0.0))) != 0))) != 0) || ((b((0x35f) < (f.param_14))) != 0))) != 0) 4801 else 5
        }
        4803 -> {
            16
        }
        4804 -> {
            writeI32(f.param_1.plus(0x234), 1)
            4803
        }
        4805 -> {
            writeI32(f.param_1.plus(0x278), 1)
            4804
        }
        4806 -> {
            if ((b(((b((f32((readF32(f.param_1.plus(0x160))) - (readF32(f.param_1.plus(0x194))))) <= (2.0))) != 0) || ((b((60.0) <= (f.fVar76))) != 0))) != 0) 4805 else 4803
        }
        4807 -> {
            writeI32(f.param_1.plus(0x234), 2)
            4803
        }
        4808 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((((f.dVar38) + (1.0))) * (readF32(f.param_1.plus(0x230)))))))
            4803
        }
        4809 -> {
            writeI32(f.param_1.plus(0x234), f.uVar27)
            4808
        }
        4810 -> {
            f.dVar38 = (((((f.param_14) / (0x120))).toDouble()) * (DAT_0012f0b8))
            4809
        }
        4811 -> {
            f.uVar27 = 2
            4810
        }
        4812 -> {
            f.uVar27 = 1
            4810
        }
        4813 -> {
            if ((b((36.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0) 4811 else 4812
        }
        4814 -> {
            if ((f.bVar14) != 0) 4807 else 4813
        }
        4815 -> {
            writeI32(f.param_1.plus(0x278), 1)
            4814
        }
        4816 -> {
            f.bVar14 = b((b((DAT_0012ef60) <= (f32((readF32(f.param_1.plus(0x28))) / (f.fVar37))))) != 0)
            4815
        }
        4817 -> {
            if ((b(((b((0.75) <= (f32((f.fVar79) / (f.fVar37))))) != 0) || ((b((readI32(f.param_1.plus(0x198))) != (0))) != 0))) != 0) 4806 else 4816
        }
        4818 -> {
            if ((b(((b(((b(((b(((b((readF32(f.param_1.plus(0x1fc))) <= (8.5))) != 0) && ((b((48.0) <= (f.fVar76))) != 0))) != 0) || ((b((84.0) <= (f.fVar76))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x194))) <= (DAT_0012f030))) != 0) || ((b((42.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0))) != 0) && ((b(((b(((b(((b((readF32(f.param_1.plus(0x1fc))) <= (8.0))) != 0) || ((b((60.0) <= (f.fVar76))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x194))) <= (DAT_0012f050))) != 0))) != 0) || ((b(((b((48.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0) || ((b((f32((readF32(f.param_1.plus(0x160))) - (readF32(f.param_1.plus(0x194))))) <= (DAT_0012ee90))) != 0))) != 0))) != 0))) != 0) 4817 else 4803
        }
        4819 -> {
            f.fVar76 = f32(readF32(f.param_1.plus(0x2c)))
            4818
        }
        4820 -> {
            3
        }
        4821 -> {
            2
        }
        4822 -> {
            if ((b((f.param_14) < (0x360))) != 0) 4821 else 4820
        }
        4823 -> {
            if ((b(((b(((b((f.fVar37) <= (f.fVar79))) != 0) || ((b((f32((f.fVar37) - (f.fVar79))) <= (0.5))) != 0))) != 0) || ((b((f32((f32((f.fVar37) - (f.fVar79))) / (f.fVar37))) <= (DAT_0012eef8))) != 0))) != 0) 4822 else 4819
        }
        4824 -> {
            f.fVar79 = f32(readF32(f.param_1.plus(0x24)))
            4823
        }
        4825 -> {
            5
        }
        4826 -> {
            if ((b((f.param_14) < (0x360))) != 0) 4825 else 1
        }
        4827 -> {
            if ((b((f.fVar37) < (3.5))) != 0) 4826 else 4802
        }
        4828 -> {
            f.fVar37 = f32(readF32(f.param_1.plus(0x19c)))
            4827
        }
        4829 -> {
            13
        }
        4830 -> {
            if ((b((5) < (f.param_14))) != 0) 4829 else 0
        }
        4831 -> {
            f.bVar15 = b((0) != 0)
            4830
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep151(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4832 -> {
            16
        }
        4833 -> {
            writeI32(f.param_1.plus(0x220), 1)
            4832
        }
        4834 -> {
            writeI32(f.param_1.plus(0x234), 1)
            4833
        }
        4835 -> {
            writeI32(f.param_1.plus(0x278), 1)
            4834
        }
        4836 -> {
            if ((b((42.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0) 4835 else 4832
        }
        4837 -> {
            f.bVar15 = b((1) != 0)
            4836
        }
        4838 -> {
            13
        }
        4839 -> {
            f.bVar15 = b((1) != 0)
            4838
        }
        4840 -> {
            if ((b(((b(((b((readF32(f.param_1.plus(0x28))) <= (readF32(f.param_1.plus(0x24))))) != 0) || ((b((f32((readF32(f.param_1.plus(0x28))) / (readF32(f.param_1.plus(0x24))))) <= (1.2))) != 0))) != 0) || ((b((9.0) <= (readF32(f.param_1.plus(0x1fc))))) != 0))) != 0) 4839 else 4837
        }
        4841 -> {
            if ((b(uLt(((f.param_14) - (0x121)), 0x11f))) != 0) 4840 else 4831
        }
        4842 -> {
            f.bVar12 = b((b((0x120) < (f.param_14))) != 0)
            4841
        }
        4843 -> {
            f.bVar1 = b((b((f.param_14) < (0x240))) != 0)
            4842
        }
        4844 -> {
            12
        }
        4845 -> {
            if ((b((f.iVar24) == (0))) != 0) 4844 else 45
        }
        4846 -> {
            11
        }
        4847 -> {
            f.iVar5 = readI32(f.param_1.plus(0x278))
            4846
        }
        4848 -> {
            45
        }
        4849 -> {
            if ((b(((b(((b((0) < (f.iVar24))) != 0) || ((b((f.iVar5) != (0))) != 0))) != 0) || ((b(((b((readI32(f.param_1.plus(0x234))) == (2))) != 0) && ((b((readF32(f.param_1.plus(0x22c))) < (readF32(f.param_1.plus(0x230))))) != 0))) != 0))) != 0) 4848 else 4847
        }
        4850 -> {
            45
        }
        4851 -> {
            43
        }
        4852 -> {
            41
        }
        4853 -> {
            if ((b((f.param_12) <= (11.0))) != 0) 4852 else 4851
        }
        4854 -> {
            if ((b(((b((f.iVar5) == (0))) != 0) && ((b(((b((f.fVar61) <= (8.0))) != 0) || ((b((readF32(f.param_1.plus(0x194))) <= (8.0))) != 0))) != 0))) != 0) 4853 else 4850
        }
        4855 -> {
            if ((b(((b(((b((f.param_13) == (0.5))) != 0) && ((b((f.param_12) < (11.0))) != 0))) != 0) && ((b((0xc60) < (f.param_14))) != 0))) != 0) 4854 else 4849
        }
        4856 -> {
            42
        }
        4857 -> {
            f.fVar37 = f32(((f.param_12) + (-(9.0))))
            4856
        }
        4858 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4857
        }
        4859 -> {
            f.fVar37 = f32(((f.param_12) + (-(8.0))))
            4856
        }
        4860 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4859
        }
        4861 -> {
            45
        }
        4862 -> {
            f.fVar34 = f32(0.5)
            4861
        }
        4863 -> {
            writeI32(f.param_1.plus(0x22c), readI32(f.param_1.plus(0x230)))
            4862
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep152(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4864 -> {
            if ((b((f.param_12) <= (7.0))) != 0) 4863 else 4860
        }
        4865 -> {
            if ((b((8.0) < (f.param_12))) != 0) 4858 else 4864
        }
        4866 -> {
            32
        }
        4867 -> {
            f.dVar38 = ((f.param_12) + (-(10.0)))
            4866
        }
        4868 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4867
        }
        4869 -> {
            if ((b((9.0) < (f.param_12))) != 0) 4868 else 4865
        }
        4870 -> {
            31
        }
        4871 -> {
            f.fVar37 = f32(((f.param_12) + (-(11.0))))
            4870
        }
        4872 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4871
        }
        4873 -> {
            if ((b((10.0) < (f.param_12))) != 0) 4872 else 4869
        }
        4874 -> {
            32
        }
        4875 -> {
            f.dVar38 = ((f.dVar38) + (-(11.5)))
            4874
        }
        4876 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4875
        }
        4877 -> {
            if ((b((11.0) < (f.param_12))) != 0) 43 else 4873
        }
        4878 -> {
            if ((b(((b(((b(((b((3.0) < (f.fVar25))) != 0) && ((b((f.param_11) < (14.5))) != 0))) != 0) && ((b((f.param_12) < (11.5))) != 0))) != 0) && ((b(((b((f.param_13) == (0.5))) != 0) && ((b((f.iVar5) == (0))) != 0))) != 0))) != 0) 4877 else 4855
        }
        4879 -> {
            45
        }
        4880 -> {
            f.fVar34 = f32(f.fVar26)
            4879
        }
        4881 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar75)))))
            4880
        }
        4882 -> {
            f.dVar38 = kotlin.math.exp(((((f.fVar37) * (DAT_0012f0d8))) * (f.dVar75)))
            4881
        }
        4883 -> {
            f.dVar75 = f.fVar34
            4882
        }
        4884 -> {
            f.fVar37 = f32(((f.param_12) + (-(10.0))))
            42
        }
        4885 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4884
        }
        4886 -> {
            25
        }
        4887 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar75)))))
            4886
        }
        4888 -> {
            f.dVar38 = kotlin.math.exp(((((f.fVar26) * (DAT_0012f0d8))) * (f.dVar75)))
            4887
        }
        4889 -> {
            f.dVar75 = f.fVar34
            4888
        }
        4890 -> {
            f.fVar26 = f32(((f.param_12) + (-(8.0))))
            4889
        }
        4891 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4890
        }
        4892 -> {
            25
        }
        4893 -> {
            writeI32(f.param_1.plus(0x22c), readI32(f.param_1.plus(0x230)))
            4892
        }
        4894 -> {
            if ((b((f.param_12) <= (7.0))) != 0) 4893 else 4891
        }
        4895 -> {
            f.fVar26 = f32(((f.param_12) + (-(9.0))))
            4889
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep153(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4896 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4895
        }
        4897 -> {
            if ((b((f.param_12) <= (8.0))) != 0) 4894 else 4896
        }
        4898 -> {
            if ((b((f.param_12) <= (9.0))) != 0) 4897 else 4885
        }
        4899 -> {
            f.fVar37 = f32(((f.param_12) + (-(11.0))))
            42
        }
        4900 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4899
        }
        4901 -> {
            if ((b((f.param_12) <= (10.0))) != 0) 4898 else 4900
        }
        4902 -> {
            39
        }
        4903 -> {
            if ((b((11.0) < (f.param_12))) != 0) 4902 else 41
        }
        4904 -> {
            45
        }
        4905 -> {
            if ((b(((b((8.0) < (f.fVar61))) != 0) && ((b((8.0) < (readF32(f.param_1.plus(0x194))))) != 0))) != 0) 4904 else 4903
        }
        4906 -> {
            if ((b(((b(((b(((b((f.param_12) < (10.5))) != 0) && ((b((DAT_0012f068) < (f.dVar30))) != 0))) != 0) && ((b((f.param_11) < (14.5))) != 0))) != 0) && ((b(((b(((b((DAT_0012eef8) < (kotlin.math.abs(f32((f.fVar76) + (f.param_12)))))) != 0) && ((b((f.param_13) == (0.5))) != 0))) != 0) && ((b(((b((readI32(f.param_1.plus(0x234))) == (0))) != 0) && ((b((f.iVar5) == (0))) != 0))) != 0))) != 0))) != 0) 4905 else 4878
        }
        4907 -> {
            45
        }
        4908 -> {
            f.fVar34 = f32(f.fVar26)
            4907
        }
        4909 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar75)))))
            4908
        }
        4910 -> {
            f.dVar38 = kotlin.math.exp(((((f.dVar38) * (DAT_0012f0d8))) * (f.dVar75)))
            4909
        }
        4911 -> {
            f.dVar75 = f.fVar34
            4910
        }
        4912 -> {
            f.dVar38 = ((f.dVar38) + (-(11.5)))
            4911
        }
        4913 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4912
        }
        4914 -> {
            f.dVar38 = ((f.param_12) + (-(11.0)))
            4911
        }
        4915 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4914
        }
        4916 -> {
            if ((b((10.5) <= (f.param_12))) != 0) 4913 else 4915
        }
        4917 -> {
            28
        }
        4918 -> {
            f.dVar38 = ((f.dVar38) + (f.dVar75))
            4917
        }
        4919 -> {
            f.dVar75 = -(9.2)
            4918
        }
        4920 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4919
        }
        4921 -> {
            40
        }
        4922 -> {
            f.dVar75 = -(8.2)
            4921
        }
        4923 -> {
            37
        }
        4924 -> {
            if ((b((f.param_12) <= (7.0))) != 0) 4923 else 4922
        }
        4925 -> {
            if ((b((f.param_12) <= (8.0))) != 0) 4924 else 4920
        }
        4926 -> {
            f.dVar75 = -(9.5)
            4918
        }
        4927 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4926
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep154(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4928 -> {
            24
        }
        4929 -> {
            f.dVar75 = ((f.dVar38) + (f.dVar75))
            4928
        }
        4930 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4929
        }
        4931 -> {
            f.dVar75 = -(10.2)
            40
        }
        4932 -> {
            25
        }
        4933 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar75)))))
            4932
        }
        4934 -> {
            f.dVar38 = kotlin.math.exp(((((((f.param_12) + (-(10.0)))) * (DAT_0012f0d8))) * (f.dVar75)))
            4933
        }
        4935 -> {
            f.dVar75 = readF32(f.param_1.plus(0x230))
            4934
        }
        4936 -> {
            if ((b(((b((DAT_0012f100) < (f.dVar28))) != 0) || ((b((DAT_0012f108) < (f.dVar75))) != 0))) != 0) 4935 else 4931
        }
        4937 -> {
            if ((b((9.5) <= (f.param_12))) != 0) 4936 else 4927
        }
        4938 -> {
            if ((b((f.param_12) <= (9.0))) != 0) 4925 else 4937
        }
        4939 -> {
            if ((b((f.param_12) <= (10.0))) != 0) 4938 else 4916
        }
        4940 -> {
            31
        }
        4941 -> {
            f.fVar37 = f32(((f.param_12) + (-(12.0))))
            4940
        }
        4942 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4941
        }
        4943 -> {
            if ((b((11.0) < (f.param_12))) != 0) 39 else 4939
        }
        4944 -> {
            if ((b(((b((f.fVar61) <= (8.0))) != 0) || ((b((readF32(f.param_1.plus(0x194))) <= (8.0))) != 0))) != 0) 4943 else 4907
        }
        4945 -> {
            if ((b(((b(((b(((b((f.param_12) < (11.0))) != 0) && ((b((3.0) < (f.fVar25))) != 0))) != 0) && ((b(((b((f.param_11) < (14.5))) != 0) || ((b(((b((f.dVar29) < (6.3))) != 0) && ((b((7.5) < (f.fVar83))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.param_13) == (0.5))) != 0) && ((b((f.iVar5) == (0))) != 0))) != 0))) != 0) 4944 else 4906
        }
        4946 -> {
            25
        }
        4947 -> {
            writeI32(f.param_1.plus(0x22c), readI32(f.param_1.plus(0x230)))
            4946
        }
        4948 -> {
            22
        }
        4949 -> {
            f.dVar38 = ((((f.fVar79) * (DAT_0012f0d8))) * (f.dVar75))
            4948
        }
        4950 -> {
            f.dVar75 = f.fVar34
            4949
        }
        4951 -> {
            f.fVar79 = f32(((f.param_10) + (-(10.0))))
            36
        }
        4952 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4951
        }
        4953 -> {
            24
        }
        4954 -> {
            f.dVar75 = ((f.dVar28) + (f.dVar75))
            4953
        }
        4955 -> {
            f.dVar75 = -(10.5)
            35
        }
        4956 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4955
        }
        4957 -> {
            if ((b((9.5) < (f.param_10))) != 0) 4956 else 4952
        }
        4958 -> {
            if ((b((9.0) < (f.param_10))) != 0) 4957 else 37
        }
        4959 -> {
            27
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep155(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4960 -> {
            f.dVar38 = ((((((f.param_10) + (-(11.0)))) * (DAT_0012f0d8))) * (f.dVar75))
            4959
        }
        4961 -> {
            f.dVar75 = readF32(f.param_1.plus(0x230))
            4960
        }
        4962 -> {
            30
        }
        4963 -> {
            if ((b((10.5) < (f.param_10))) != 0) 4962 else 4961
        }
        4964 -> {
            if ((b((10.0) < (f.param_10))) != 0) 4963 else 4958
        }
        4965 -> {
            24
        }
        4966 -> {
            f.dVar75 = ((f.dVar28) + (f.dVar75))
            4965
        }
        4967 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4966
        }
        4968 -> {
            f.dVar75 = f.dVar29
            34
        }
        4969 -> {
            if ((b(((b((DAT_0012f0f8) < (f.dVar28))) != 0) && ((run { run { f.dVar75 = DAT_0012f0e0; DAT_0012f0e0 }; b((10.5) <= (f.param_12)) }) != 0))) != 0) 4968 else 34
        }
        4970 -> {
            36
        }
        4971 -> {
            f.fVar79 = f32(f32((f.param_10) + (f.fVar79)))
            4970
        }
        4972 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4971
        }
        4973 -> {
            35
        }
        4974 -> {
            f.dVar75 = -(12.2)
            4973
        }
        4975 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4974
        }
        4976 -> {
            if ((b((11.5) <= (f.param_10))) != 0) 4975 else 33
        }
        4977 -> {
            34
        }
        4978 -> {
            if ((b((11.5) <= (f.param_10))) != 0) 4977 else 33
        }
        4979 -> {
            if ((b((10.2) <= (f.dVar38))) != 0) 4976 else 4978
        }
        4980 -> {
            if ((b((f.param_10) <= (12.0))) != 0) 4979 else 4969
        }
        4981 -> {
            23
        }
        4982 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar75)))))
            4981
        }
        4983 -> {
            f.dVar38 = kotlin.math.exp(((((((f.param_10) + (-(12.0)))) * (DAT_0012f0d8))) * (f.dVar75)))
            4982
        }
        4984 -> {
            f.dVar75 = readF32(f.param_1.plus(0x230))
            4983
        }
        4985 -> {
            33
        }
        4986 -> {
            24
        }
        4987 -> {
            f.dVar75 = ((f.dVar28) + (-(11.5)))
            4986
        }
        4988 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            4987
        }
        4989 -> {
            if ((b(((b((5.0) <= (f.fVar37))) != 0) || ((b((f.fVar83) <= (6.5))) != 0))) != 0) 4988 else 4985
        }
        4990 -> {
            if ((b(((b((f.param_10) <= (11.5))) != 0) && ((b((10.5) <= (f.param_12))) != 0))) != 0) 4989 else 4984
        }
        4991 -> {
            if ((b(((b((f.dVar28) <= (DAT_0012f0f0))) != 0) || ((b((kotlin.math.abs(f32((f.fVar76) + (f.param_12)))) <= (0.3))) != 0))) != 0) 4990 else 4980
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep156(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        4992 -> {
            33
        }
        4993 -> {
            if ((b((f.param_10) <= (11.5))) != 0) 4992 else 34
        }
        4994 -> {
            if ((b(((b((10.5) <= (f.param_12))) != 0) || ((b((DAT_0012ef60) <= (f32((f.fVar37) - (readF32(f.param_1.plus(0x194))))))) != 0))) != 0) 4991 else 4993
        }
        4995 -> {
            f.dVar75 = f.dVar29
            4994
        }
        4996 -> {
            f.dVar29 = -(12.5)
            4995
        }
        4997 -> {
            if ((b((11.0) < (f.param_10))) != 0) 4996 else 4964
        }
        4998 -> {
            45
        }
        4999 -> {
            if ((b(((b(((b((12.0) < (f.param_10))) != 0) && ((b((10.5) < (f.param_12))) != 0))) != 0) || ((b(((b((8.0) < (f.fVar61))) != 0) && ((b((8.0) < (readF32(f.param_1.plus(0x194))))) != 0))) != 0))) != 0) 4998 else 4997
        }
        5000 -> {
            38
        }
        5001 -> {
            if ((b(((b(((b(((b((9.0) <= (f.fVar61))) != 0) || ((b(((b((13.0) <= (f.param_11))) != 0) && ((b((DAT_0012f0e8) <= (f.dVar38))) != 0))) != 0))) != 0) || ((b((14.5) <= (f.param_11))) != 0))) != 0) || ((b(((b(((b((11.0) <= (f.param_12))) != 0) || ((b(((b(((b((DAT_0012f0e8) <= (f.dVar38))) != 0) && ((b((f32((f.fVar76) + (f.param_12))) <= (DAT_0012f018))) != 0))) != 0) && ((b((5.3) <= (f.dVar29))) != 0))) != 0))) != 0) || ((b(((b((readI32(f.param_1.plus(0x234))) != (0))) != 0) || ((f.bVar13) != 0))) != 0))) != 0))) != 0) 5000 else 4999
        }
        5002 -> {
            if ((b((2.3) < (f.dVar30))) != 0) 5001 else 38
        }
        5003 -> {
            12
        }
        5004 -> {
            if ((b(((b(((b(((b(((b((5.5) < (f.fVar37))) != 0) && ((b((f.param_12) < (10.5))) != 0))) != 0) && ((b((f.fVar83) < (8.0))) != 0))) != 0) && ((b(((b((readF32(f.param_1.plus(0x1f8))) < (6.8))) != 0) && ((b(!((f.bVar13) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b((f.param_12) < (11.0))) != 0) && ((b((readF32(f.param_1.plus(0x194))) < (4.0))) != 0))) != 0) && ((b(((b((2.0) < (f32((readF32(f.param_1.plus(0x160))) - (readF32(f.param_1.plus(0x194))))))) != 0) && ((b(((b((10.0) < (f.param_12))) != 0) && ((b((11.0) < (readF32(f.param_1.plus(0x174))))) != 0))) != 0))) != 0))) != 0))) != 0) 5003 else 5002
        }
        5005 -> {
            29
        }
        5006 -> {
            f.dVar38 = ((((f.dVar38) * (DAT_0012f0d8))) * (f.dVar75))
            5005
        }
        5007 -> {
            f.dVar75 = f.fVar34
            5006
        }
        5008 -> {
            f.dVar38 = ((f.dVar28) + (DAT_0012f0e0))
            32
        }
        5009 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            5008
        }
        5010 -> {
            f.dVar38 = f.fVar37
            32
        }
        5011 -> {
            f.fVar37 = f32(((f.param_10) + (-(12.0))))
            31
        }
        5012 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            5011
        }
        5013 -> {
            45
        }
        5014 -> {
            f.fVar34 = f32(0.5)
            5013
        }
        5015 -> {
            writeI32(f.param_1.plus(0x22c), readI32(f.param_1.plus(0x230)))
            5014
        }
        5016 -> {
            28
        }
        5017 -> {
            f.dVar38 = ((f.dVar28) + (-(11.5)))
            5016
        }
        5018 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            5017
        }
        5019 -> {
            if ((b((10.0) < (f.param_10))) != 0) 30 else 5015
        }
        5020 -> {
            26
        }
        5021 -> {
            if ((b((11.0) < (f.param_10))) != 0) 5020 else 5019
        }
        5022 -> {
            if ((b((f.param_10) <= (12.0))) != 0) 5021 else 5012
        }
        5023 -> {
            if ((b((13.0) < (f.param_10))) != 0) 5009 else 5022
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep157(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        5024 -> {
            f.dVar38 = ((f.dVar28) + (-(13.5)))
            32
        }
        5025 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            5024
        }
        5026 -> {
            if ((b((f.param_10) <= (14.0))) != 0) 5023 else 5025
        }
        5027 -> {
            45
        }
        5028 -> {
            if ((b((15.0) < (f.param_10))) != 0) 5027 else 5026
        }
        5029 -> {
            if ((b(((b((4.0) < (f.fVar25))) != 0) && ((b(((b(((b((f.param_11) < (13.2))) != 0) && ((b((0.5) < (f32((f.fVar76) + (f.param_12))))) != 0))) != 0) && ((b(!((f.bVar13) != 0))) != 0))) != 0))) != 0) 5028 else 5004
        }
        5030 -> {
            f.fVar79 = f32(-(12.0))
            5029
        }
        5031 -> {
            44
        }
        5032 -> {
            if ((b(((b(((b((5.6) < (f.dVar29))) != 0) && ((b((f.fVar83) < (8.2))) != 0))) != 0) && ((b(!((f.bVar13) != 0))) != 0))) != 0) 5031 else 5030
        }
        5033 -> {
            f.fVar83 = f32(readF32(f.param_1.plus(0x254)))
            5032
        }
        5034 -> {
            f.bVar13 = b((b((f.iVar5) != (0))) != 0)
            5033
        }
        5035 -> {
            if ((b(((b(((b((1.5) <= (f.fVar25))) != 0) || ((b((7.0) <= (readF32(f.param_1.plus(0x1fc))))) != 0))) != 0) || ((b((f.iVar5) != (0))) != 0))) != 0) 5034 else 44
        }
        5036 -> {
            45
        }
        5037 -> {
            f.fVar34 = f32(f.fVar26)
            5036
        }
        5038 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar75)))))
            5037
        }
        5039 -> {
            f.dVar38 = kotlin.math.exp(f.dVar38)
            5038
        }
        5040 -> {
            f.dVar38 = ((((f.dVar38) * (DAT_0012f0d8))) * (f.dVar75))
            29
        }
        5041 -> {
            f.dVar75 = f.fVar34
            5040
        }
        5042 -> {
            f.dVar38 = ((f.dVar28) + (-(14.5)))
            5041
        }
        5043 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            5042
        }
        5044 -> {
            45
        }
        5045 -> {
            f.fVar34 = f32(f.fVar26)
            5044
        }
        5046 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar75)))))
            5045
        }
        5047 -> {
            f.dVar38 = kotlin.math.exp(((((f.dVar38) * (DAT_0012f0d8))) * (f.dVar75)))
            5046
        }
        5048 -> {
            f.dVar75 = f.fVar34
            5047
        }
        5049 -> {
            f.dVar38 = ((f.dVar28) + (f.dVar38))
            28
        }
        5050 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            5049
        }
        5051 -> {
            f.dVar38 = DAT_0012f110
            5050
        }
        5052 -> {
            if ((b((13.5) < (f.param_10))) != 0) 5051 else 5050
        }
        5053 -> {
            f.dVar38 = DAT_0012f0e0
            5052
        }
        5054 -> {
            45
        }
        5055 -> {
            f.fVar34 = f32(f.fVar26)
            5054
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep158(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        5056 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar75)))))
            5055
        }
        5057 -> {
            f.dVar38 = kotlin.math.exp(f.dVar38)
            5056
        }
        5058 -> {
            f.dVar38 = ((((f32((f.param_10) + (f.fVar79))) * (DAT_0012f0d8))) * (f.dVar75))
            27
        }
        5059 -> {
            f.dVar75 = readF32(f.param_1.plus(0x230))
            5058
        }
        5060 -> {
            if ((b((14.0) < (f.param_10))) != 0) 26 else 5053
        }
        5061 -> {
            if ((b((f.param_10) <= (14.5))) != 0) 5060 else 5043
        }
        5062 -> {
            f.dVar38 = ((f.param_10) + (-(15.0)))
            5041
        }
        5063 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            5062
        }
        5064 -> {
            if ((b((f.param_10) <= (15.0))) != 0) 5061 else 5063
        }
        5065 -> {
            12
        }
        5066 -> {
            if ((b(((b(((b(((b((readF32(f.param_1.plus(0x26c))) < (0.3))) != 0) && ((b(((b((f32((readF32(f.param_1.plus(0x270))) + (readF32(f.param_1.plus(0x26c))))) < (0.0))) != 0) && ((b((-(0.35)) < (f.dVar75))) != 0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x1fc))) < (7.3))) != 0))) != 0) || ((b(((b((0) < (readI32(f.param_1.plus(0x25c))))) != 0) && ((b((DAT_0012ee90) < (f32((f32((readI32(f.param_1.plus(0x264))).toDouble())) / (f32((readI32(f.param_1.plus(0x25c))).toDouble())))))) != 0))) != 0))) != 0) 5065 else 5064
        }
        5067 -> {
            45
        }
        5068 -> {
            if ((b(((b((f.param_14) < (0x360))) != 0) && ((b((f.iVar24) == (1))) != 0))) != 0) 5067 else 5066
        }
        5069 -> {
            if ((b(((b(((b(((b(((b((0x240) < (f.param_14))) != 0) && ((b((14.0) < (f.param_11))) != 0))) != 0) && ((b(((b((13.0) < (f.param_10))) != 0) && ((b(((b((f.dVar30) < (2.3))) != 0) && ((b((f.iVar5) == (0))) != 0))) != 0))) != 0))) != 0) && ((b((1.5) < (f.fVar25))) != 0))) != 0) && ((b(((b(((b((f.param_10) < (14.0))) != 0) && ((b((1.2) < (f.dVar30))) != 0))) != 0) && ((b((readI32(f.param_1.plus(0x278))) == (0))) != 0))) != 0))) != 0) 5068 else 5035
        }
        5070 -> {
            f.dVar30 = f.fVar25
            5069
        }
        5071 -> {
            45
        }
        5072 -> {
            writeF32(f.param_1.plus(0x22c), f32(readF32(f.param_1.plus(0x230))))
            5071
        }
        5073 -> {
            if ((b((readF32(f.param_1.plus(0x230))) <= (readF32(f.param_1.plus(0x22c))))) != 0) 5072 else 5071
        }
        5074 -> {
            f.fVar34 = f32(0.5)
            5071
        }
        5075 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar29)))))
            25
        }
        5076 -> {
            f.dVar38 = kotlin.math.exp(((((f.dVar75) * (DAT_0012f0d8))) * (f.dVar29)))
            5075
        }
        5077 -> {
            f.dVar29 = f.fVar34
            5076
        }
        5078 -> {
            f.dVar75 = ((f.dVar28) + (-(14.5)))
            24
        }
        5079 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x230)))
            5078
        }
        5080 -> {
            34
        }
        5081 -> {
            f.dVar75 = DAT_0012f120
            5080
        }
        5082 -> {
            if ((b(((b(((b((f.param_10) <= (13.5))) != 0) && ((run { run { f.dVar75 = DAT_0012f0e0; DAT_0012f0e0 }; b((f.param_10) <= (13.0)) }) != 0))) != 0) && ((run { run { f.dVar75 = DAT_0012f118; DAT_0012f118 }; b((12.5) < (f.param_10)) }) != 0))) != 0) 5081 else 5080
        }
        5083 -> {
            f.dVar75 = DAT_0012f128
            5082
        }
        5084 -> {
            33
        }
        5085 -> {
            if ((b((14.0) < (f.param_10))) != 0) 5084 else 5083
        }
        5086 -> {
            if ((b((f.param_10) <= (14.5))) != 0) 5085 else 5079
        }
        5087 -> {
            45
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep159(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        5088 -> {
            f.fVar34 = f32(0.5)
            5087
        }
        5089 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((f.dVar38) * (f.dVar75)))))
            23
        }
        5090 -> {
            f.dVar38 = kotlin.math.exp(f.dVar38)
            5089
        }
        5091 -> {
            f.dVar38 = ((((((f.param_10) + (-(15.0)))) * (DAT_0012f0d8))) * (f.dVar75))
            22
        }
        5092 -> {
            f.dVar75 = readF32(f.param_1.plus(0x230))
            5091
        }
        5093 -> {
            if ((b((15.0) < (f.param_10))) != 0) 5092 else 5086
        }
        5094 -> {
            12
        }
        5095 -> {
            if ((b(((b((0) < (readI32(f.param_1.plus(0x25c))))) != 0) && ((b((DAT_0012ee90) < (f32((f32((readI32(f.param_1.plus(0x264))).toDouble())) / (f32((readI32(f.param_1.plus(0x25c))).toDouble())))))) != 0))) != 0) 5094 else 5093
        }
        5096 -> {
            if ((b((f.iVar24) != (1))) != 0) 5095 else 5071
        }
        5097 -> {
            if ((b(((b((readF32(f.param_1.plus(0x298))) < (2.8))) != 0) || ((b(((b((readF32(f.param_1.plus(0x298))) < (3.5))) != 0) && ((b((48.0) < (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0))) != 0) 5073 else 5096
        }
        5098 -> {
            if ((b(((b(((b(((b(((b(((b((f.iVar5) == (0))) != 0) && ((b((13.1) < (f.param_11))) != 0))) != 0) && ((b((12.0) < (f.param_10))) != 0))) != 0) && ((b((f.fVar25) < (2.5))) != 0))) != 0) && ((b(((b((f.iVar24) == (0))) != 0) || ((b((1.0) < (f32((f.fVar37) - (readF32(f.param_1.plus(0x194))))))) != 0))) != 0))) != 0) && ((b(((b((0x240) < (f.param_14))) != 0) && ((b(((b((f32((f.fVar76) + (f.param_12))) < (DAT_0012eef8))) != 0) && ((b((readI32(f.param_1.plus(0x278))) == (0))) != 0))) != 0))) != 0))) != 0) 5097 else 5070
        }
        5099 -> {
            f.fVar79 = f32(-(14.0))
            5098
        }
        5100 -> {
            f.fVar76 = f32(f32((f.fVar70) - (f.param_10)))
            5099
        }
        5101 -> {
            f.iVar5 = readI32(f.param_1.plus(0x198))
            5100
        }
        5102 -> {
            12
        }
        5103 -> {
            45
        }
        5104 -> {
            if ((b((readI32(f.param_1.plus(0x234))) < (2))) != 0) 5103 else 5102
        }
        5105 -> {
            if ((b(((b((13.0) < (f.param_12))) != 0) && ((b(((b((f.fVar70) < (0.6))) != 0) || ((b((f.fVar31) < (0.6))) != 0))) != 0))) != 0) 5104 else 5101
        }
        5106 -> {
            45
        }
        5107 -> {
            if ((b(((b(((b((f.dVar29) < (DAT_0012f078))) != 0) && ((run { run { f.fVar79 = f32(readF32(f.param_1.plus(0x194))); f32(readF32(f.param_1.plus(0x194))) }; b((f.fVar79) < (3.5)) }) != 0))) != 0) && ((b(((b((1.2) < (f32((f.fVar37) - (f.fVar79))))) != 0) && ((b(((b((3.0) < (f.fVar79))) != 0) && ((b((6.5) < (readF32(f.param_1.plus(0x254))))) != 0))) != 0))) != 0))) != 0) 5106 else 5105
        }
        5108 -> {
            f.dVar29 = f.fVar37
            5107
        }
        5109 -> {
            10
        }
        5110 -> {
            if ((b((f.dVar75) <= (DAT_0012f0d0))) != 0) 5109 else 5108
        }
        5111 -> {
            f.dVar75 = readF32(f.param_1.plus(0x270))
            5110
        }
        5112 -> {
            10
        }
        5113 -> {
            if ((b(((b(((b((DAT_0012f0c8) <= (f.dVar38))) != 0) && ((b((9.0) <= (f.fVar61))) != 0))) != 0) || ((run { run { f.fVar37 = f32(readF32(f.param_1.plus(600))); f32(readF32(f.param_1.plus(600))) }; b((9.5) <= (f.fVar37)) }) != 0))) != 0) 5112 else 5111
        }
        5114 -> {
            f.dVar38 = f.param_12
            5113
        }
        5115 -> {
            f.bVar16 = b((1) != 0)
            21
        }
        5116 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(f.dVar38)))
            21
        }
        5117 -> {
            writeI32(f.param_1.plus(0x234), 2)
            5116
        }
        5118 -> {
            writeI32(f.param_1.plus(0x220), 1)
            5117
        }
        5119 -> {
            f.dVar38 = ((readF32(f.param_1.plus(0x230))) * (DAT_0012ee70))
            5118
        }
        else -> error("bad C state: $pc")
    }
}

