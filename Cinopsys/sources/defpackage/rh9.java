package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class rh9 {
    public static final zk4 a = new zk4(new za7((byte) 20), (byte) 1);

    public static void a(a6a a6aVar, String str, wh9 wh9Var, String str2, boolean z, Integer num, String str3, String str4, String str5, Double d, Integer num2, String str6, String str7, List list, String str8, Integer num3, Integer num4, String str9, Integer num5, boolean z2, int i) {
        boolean z3 = (i & 8) != 0 ? false : z;
        Integer num6 = (i & 16) != 0 ? null : num;
        String str10 = (i & 128) != 0 ? null : str5;
        Double d2 = (i & 256) != 0 ? null : d;
        Integer num7 = (i & 512) != 0 ? null : num2;
        String str11 = (i & 1024) != 0 ? null : str6;
        String str12 = (i & 2048) != 0 ? null : str7;
        List list2 = (i & 4096) != 0 ? mp4.q : list;
        String str13 = (i & 8192) != 0 ? null : str8;
        Integer num8 = (i & 16384) != 0 ? null : num3;
        String str14 = (65536 & i) != 0 ? null : str9;
        Integer num9 = (131072 & i) != 0 ? null : num5;
        boolean z4 = (i & 262144) == 0 ? z2 : false;
        a6aVar.getClass();
        str.getClass();
        str2.getClass();
        list2.getClass();
        if (xcg.X0(str2) || xcg.X0(str)) {
            return;
        }
        zi8 zi8Var = new zi8();
        if (num4 != null) {
        }
        if (str14 != null) {
            String str15 = xcg.X0(str14) ? null : str14;
            if (str15 != null) {
            }
        }
        if (num9 != null) {
            zi8Var.put(zs6.w, String.valueOf(num9.intValue()));
        }
        a6aVar.c(new qh9(str, wh9Var, str2, num6, str10, str3, str4, d2, z3, zi8Var.b(), num7, str11, str12, list2, str13, null, num8, 32768), z4);
    }
}
