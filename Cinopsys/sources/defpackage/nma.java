package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class nma {
    public final wv0 a;
    public final ahd b;
    public final ya8 c;
    public final ob8 d;
    public final utg e;
    public final ate f;
    public final gui g;
    public final bug h;
    public final mbj i;
    public final guj j;
    public final cd9 k;
    public final ef8 l;
    public final hb7 m;

    public nma(wv0 wv0Var, ahd ahdVar, ya8 ya8Var, ob8 ob8Var, utg utgVar, ate ateVar, gui guiVar, bug bugVar, mbj mbjVar, guj gujVar, cd9 cd9Var) {
        wv0Var.getClass();
        ahdVar.getClass();
        ya8Var.getClass();
        ob8Var.getClass();
        utgVar.getClass();
        ateVar.getClass();
        guiVar.getClass();
        bugVar.getClass();
        mbjVar.getClass();
        gujVar.getClass();
        cd9Var.getClass();
        this.a = wv0Var;
        this.b = ahdVar;
        this.c = ya8Var;
        this.d = ob8Var;
        this.e = utgVar;
        this.f = ateVar;
        this.g = guiVar;
        this.h = bugVar;
        this.i = mbjVar;
        this.j = gujVar;
        this.k = cd9Var;
        this.l = new ef8("OfflineFirstCustomListRepo");
        this.m = dtk.b(new x5a((byte) 7));
    }

    public static Map p(List list, wh9 wh9Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((l58) obj).b() == wh9Var) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            l58 l58Var = (l58) obj2;
            Integer numC = l58Var.c();
            k3b k3bVar = null;
            if (numC != null) {
                if (numC.intValue() <= 0) {
                    numC = null;
                }
                if (numC != null) {
                    k3bVar = new k3b(l58Var.a(), Integer.valueOf(numC.intValue()));
                }
            }
            if (k3bVar != null) {
                arrayList2.add(k3bVar);
            }
        }
        return jk8.b0(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x028f A[Catch: Exception -> 0x063c, TryCatch #0 {Exception -> 0x063c, blocks: (B:13:0x0034, B:102:0x062d, B:103:0x0632, B:16:0x0049, B:91:0x056b, B:93:0x0573, B:96:0x057b, B:99:0x0581, B:19:0x0065, B:89:0x0510, B:22:0x007f, B:25:0x00c7, B:29:0x012f, B:32:0x0192, B:66:0x0398, B:35:0x01f1, B:43:0x0289, B:45:0x028f, B:47:0x0297, B:49:0x029d, B:51:0x02a4, B:53:0x02aa, B:55:0x02b2, B:39:0x0220), top: B:110:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0297 A[Catch: Exception -> 0x063c, TryCatch #0 {Exception -> 0x063c, blocks: (B:13:0x0034, B:102:0x062d, B:103:0x0632, B:16:0x0049, B:91:0x056b, B:93:0x0573, B:96:0x057b, B:99:0x0581, B:19:0x0065, B:89:0x0510, B:22:0x007f, B:25:0x00c7, B:29:0x012f, B:32:0x0192, B:66:0x0398, B:35:0x01f1, B:43:0x0289, B:45:0x028f, B:47:0x0297, B:49:0x029d, B:51:0x02a4, B:53:0x02aa, B:55:0x02b2, B:39:0x0220), top: B:110:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x029d A[Catch: Exception -> 0x063c, TryCatch #0 {Exception -> 0x063c, blocks: (B:13:0x0034, B:102:0x062d, B:103:0x0632, B:16:0x0049, B:91:0x056b, B:93:0x0573, B:96:0x057b, B:99:0x0581, B:19:0x0065, B:89:0x0510, B:22:0x007f, B:25:0x00c7, B:29:0x012f, B:32:0x0192, B:66:0x0398, B:35:0x01f1, B:43:0x0289, B:45:0x028f, B:47:0x0297, B:49:0x029d, B:51:0x02a4, B:53:0x02aa, B:55:0x02b2, B:39:0x0220), top: B:110:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x02a4 A[Catch: Exception -> 0x063c, TryCatch #0 {Exception -> 0x063c, blocks: (B:13:0x0034, B:102:0x062d, B:103:0x0632, B:16:0x0049, B:91:0x056b, B:93:0x0573, B:96:0x057b, B:99:0x0581, B:19:0x0065, B:89:0x0510, B:22:0x007f, B:25:0x00c7, B:29:0x012f, B:32:0x0192, B:66:0x0398, B:35:0x01f1, B:43:0x0289, B:45:0x028f, B:47:0x0297, B:49:0x029d, B:51:0x02a4, B:53:0x02aa, B:55:0x02b2, B:39:0x0220), top: B:110:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x02aa A[Catch: Exception -> 0x063c, TryCatch #0 {Exception -> 0x063c, blocks: (B:13:0x0034, B:102:0x062d, B:103:0x0632, B:16:0x0049, B:91:0x056b, B:93:0x0573, B:96:0x057b, B:99:0x0581, B:19:0x0065, B:89:0x0510, B:22:0x007f, B:25:0x00c7, B:29:0x012f, B:32:0x0192, B:66:0x0398, B:35:0x01f1, B:43:0x0289, B:45:0x028f, B:47:0x0297, B:49:0x029d, B:51:0x02a4, B:53:0x02aa, B:55:0x02b2, B:39:0x0220), top: B:110:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x02b2 A[Catch: Exception -> 0x063c, TRY_LEAVE, TryCatch #0 {Exception -> 0x063c, blocks: (B:13:0x0034, B:102:0x062d, B:103:0x0632, B:16:0x0049, B:91:0x056b, B:93:0x0573, B:96:0x057b, B:99:0x0581, B:19:0x0065, B:89:0x0510, B:22:0x007f, B:25:0x00c7, B:29:0x012f, B:32:0x0192, B:66:0x0398, B:35:0x01f1, B:43:0x0289, B:45:0x028f, B:47:0x0297, B:49:0x029d, B:51:0x02a4, B:53:0x02aa, B:55:0x02b2, B:39:0x0220), top: B:110:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0320  */
    /* JADX WARN: Code duplicated, block: B:59:0x0323  */
    /* JADX WARN: Code duplicated, block: B:62:0x034c A[Catch: Exception -> 0x0638, TryCatch #1 {Exception -> 0x0638, blocks: (B:84:0x04bb, B:86:0x0502, B:77:0x0445, B:79:0x0449, B:81:0x0450, B:70:0x03ae, B:72:0x03b4, B:74:0x03ba, B:60:0x0342, B:62:0x034c, B:64:0x0354), top: B:111:0x0342 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0354 A[Catch: Exception -> 0x0638, TRY_LEAVE, TryCatch #1 {Exception -> 0x0638, blocks: (B:84:0x04bb, B:86:0x0502, B:77:0x0445, B:79:0x0449, B:81:0x0450, B:70:0x03ae, B:72:0x03b4, B:74:0x03ba, B:60:0x0342, B:62:0x034c, B:64:0x0354), top: B:111:0x0342 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:72:0x03b4 A[Catch: Exception -> 0x0638, TryCatch #1 {Exception -> 0x0638, blocks: (B:84:0x04bb, B:86:0x0502, B:77:0x0445, B:79:0x0449, B:81:0x0450, B:70:0x03ae, B:72:0x03b4, B:74:0x03ba, B:60:0x0342, B:62:0x034c, B:64:0x0354), top: B:111:0x0342 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x03ba A[Catch: Exception -> 0x0638, TryCatch #1 {Exception -> 0x0638, blocks: (B:84:0x04bb, B:86:0x0502, B:77:0x0445, B:79:0x0449, B:81:0x0450, B:70:0x03ae, B:72:0x03b4, B:74:0x03ba, B:60:0x0342, B:62:0x034c, B:64:0x0354), top: B:111:0x0342 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x041f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0449 A[Catch: Exception -> 0x0638, TryCatch #1 {Exception -> 0x0638, blocks: (B:84:0x04bb, B:86:0x0502, B:77:0x0445, B:79:0x0449, B:81:0x0450, B:70:0x03ae, B:72:0x03b4, B:74:0x03ba, B:60:0x0342, B:62:0x034c, B:64:0x0354), top: B:111:0x0342 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x044e  */
    /* JADX WARN: Code duplicated, block: B:83:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x0502 A[Catch: Exception -> 0x0638, TRY_LEAVE, TryCatch #1 {Exception -> 0x0638, blocks: (B:84:0x04bb, B:86:0x0502, B:77:0x0445, B:79:0x0449, B:81:0x0450, B:70:0x03ae, B:72:0x03b4, B:74:0x03ba, B:60:0x0342, B:62:0x034c, B:64:0x0354), top: B:111:0x0342 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0506  */
    /* JADX WARN: Code duplicated, block: B:93:0x0573 A[Catch: Exception -> 0x063c, TryCatch #0 {Exception -> 0x063c, blocks: (B:13:0x0034, B:102:0x062d, B:103:0x0632, B:16:0x0049, B:91:0x056b, B:93:0x0573, B:96:0x057b, B:99:0x0581, B:19:0x0065, B:89:0x0510, B:22:0x007f, B:25:0x00c7, B:29:0x012f, B:32:0x0192, B:66:0x0398, B:35:0x01f1, B:43:0x0289, B:45:0x028f, B:47:0x0297, B:49:0x029d, B:51:0x02a4, B:53:0x02aa, B:55:0x02b2, B:39:0x0220), top: B:110:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0579  */
    /* JADX WARN: Code duplicated, block: B:98:0x057f  */
    public final Object a(String str, wh9 wh9Var, String str2, String str3, String str4, Integer num, String str5, Double d, String str6, Integer num2, Integer num3, String str7, Integer num4, String str8, Integer num5, String str9, Integer num6, String str10, la3 la3Var) {
        xla xlaVar;
        String str11;
        String str12;
        String str13;
        Integer num7;
        String str14;
        Double d2;
        String str15;
        Integer num8;
        Integer num9;
        String str16;
        Integer num10;
        String str17;
        Integer num11;
        String str18;
        Object obj;
        wh9 wh9Var2;
        String str19;
        Integer num12;
        za8 za8Var;
        Integer num13;
        Integer num14;
        String str20;
        String str21;
        Integer num15;
        String str22;
        Integer num16;
        String str23;
        wh9 wh9Var3;
        String str24;
        String str25;
        String str26;
        Object objM0;
        String str27;
        String str28;
        String str29;
        jc3 jc3Var;
        Object obj2;
        wh9 wh9Var4;
        Integer num17;
        String str30;
        String str31;
        ob8 ob8Var;
        za8 za8Var2;
        Integer num18;
        Integer num19;
        String str32;
        String str33;
        String str34;
        Integer num20;
        String str35;
        Integer num21;
        String str36;
        za8 za8Var3;
        String str37;
        Integer num22;
        Object objR;
        jc3 jc3Var2;
        Object obj3;
        String str38;
        jc3 jc3Var3;
        Integer num23;
        String str39;
        String str40;
        Integer num24;
        String str41;
        Integer num25;
        Integer num26;
        String str42;
        Integer num27;
        String str43;
        za8 za8Var4;
        String str44;
        ob8 ob8Var2;
        String str45;
        wh9 wh9Var5;
        String str46;
        jc3 jc3Var4;
        String str47;
        String str48;
        String str49;
        Integer num28;
        String str50;
        Integer num29;
        Double d3;
        String str51;
        String str52;
        Integer num30;
        String str53;
        za8 za8Var5;
        String str54;
        Integer num31;
        String str55;
        Integer num32;
        Integer num33;
        wh9 wh9Var6;
        String str56;
        Long l;
        long jLongValue;
        pb8 pb8Var;
        wh9 wh9Var7;
        String str57;
        Integer num34;
        Integer num35;
        String str58;
        long j;
        wh9 wh9Var8;
        pb8 pb8Var2;
        Integer num36;
        String str59;
        String str60;
        Object objM1;
        Integer num37;
        String str61;
        za8 za8Var6;
        Integer num38;
        long j2;
        String str62;
        String str63;
        String str64;
        nma nmaVar = this;
        String str65 = str;
        if (la3Var instanceof xla) {
            xlaVar = (xla) la3Var;
            int i = xlaVar.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                xlaVar.T = i - Integer.MIN_VALUE;
            } else {
                xlaVar = new xla(nmaVar, la3Var);
            }
        } else {
            xlaVar = new xla(nmaVar, la3Var);
        }
        Object objM2 = xlaVar.R;
        int i2 = xlaVar.T;
        ya8 ya8Var = nmaVar.c;
        ob8 ob8Var3 = nmaVar.d;
        jc3 jc3Var5 = jc3.q;
        try {
            switch (i2) {
                case 0:
                    d26.N(objM2);
                    xlaVar.v = str65;
                    xlaVar.w = wh9Var;
                    str11 = str2;
                    xlaVar.x = str11;
                    str12 = str3;
                    xlaVar.y = str12;
                    str13 = str4;
                    xlaVar.z = str13;
                    num7 = num;
                    xlaVar.A = num7;
                    str14 = str5;
                    xlaVar.B = str14;
                    d2 = d;
                    xlaVar.C = d2;
                    str15 = str6;
                    xlaVar.D = str15;
                    num8 = num2;
                    xlaVar.E = num8;
                    num9 = num3;
                    xlaVar.F = num9;
                    xlaVar.G = str7;
                    xlaVar.H = num4;
                    xlaVar.I = str8;
                    xlaVar.J = num5;
                    xlaVar.K = str9;
                    xlaVar.L = num6;
                    xlaVar.M = str10;
                    xlaVar.T = 1;
                    Object objD = ya8Var.d(str65, xlaVar);
                    if (objD == jc3Var5) {
                        return jc3Var5;
                    }
                    str16 = str8;
                    num10 = num5;
                    str17 = str9;
                    num11 = num6;
                    str18 = str10;
                    obj = objD;
                    wh9Var2 = wh9Var;
                    str19 = str7;
                    num12 = num4;
                    za8Var = (za8) obj;
                    if (za8Var == null) {
                        return new oma("List not found");
                    }
                    num13 = num12;
                    if (za8Var.p) {
                        return nmaVar.f("add to", str65);
                    }
                    if (xcg.X0(str11)) {
                        return new oma("Missing item id");
                    }
                    xlaVar.v = str65;
                    xlaVar.w = wh9Var2;
                    xlaVar.x = str11;
                    xlaVar.y = str12;
                    xlaVar.z = str13;
                    xlaVar.A = num7;
                    xlaVar.B = str14;
                    xlaVar.C = d2;
                    xlaVar.D = str15;
                    xlaVar.E = num8;
                    xlaVar.F = num9;
                    xlaVar.G = str19;
                    num14 = num13;
                    xlaVar.H = num14;
                    str20 = str65;
                    str21 = str16;
                    xlaVar.I = str21;
                    num15 = num10;
                    xlaVar.J = num15;
                    str22 = str17;
                    xlaVar.K = str22;
                    Integer num39 = num11;
                    xlaVar.L = num39;
                    num16 = num39;
                    str23 = str18;
                    xlaVar.M = str23;
                    xlaVar.N = za8Var;
                    xlaVar.T = 2;
                    wh9Var3 = wh9Var2;
                    tgd tgdVar = ob8Var3.a;
                    str24 = str11;
                    str25 = str12;
                    str26 = str19;
                    objM0 = leg.M0(xlaVar, new eb8(str20, ob8Var3, wh9Var3, str24, null, (byte) 0), tgdVar, true, false);
                    if (objM0 == jc3Var5) {
                        return jc3Var5;
                    }
                    str27 = str22;
                    str28 = str23;
                    str29 = str24;
                    jc3Var = jc3Var5;
                    obj2 = objM0;
                    wh9Var4 = wh9Var3;
                    num17 = num15;
                    str30 = str21;
                    str31 = str20;
                    ob8Var = ob8Var3;
                    za8Var2 = za8Var;
                    num18 = num8;
                    num19 = num9;
                    str32 = str26;
                    str33 = str13;
                    str34 = str25;
                    try {
                        if (((Boolean) obj2).booleanValue()) {
                            return new oma("Item already in list");
                        }
                        xlaVar.v = str31;
                        xlaVar.w = wh9Var4;
                        xlaVar.x = str29;
                        xlaVar.y = str34;
                        xlaVar.z = str33;
                        xlaVar.A = num7;
                        xlaVar.B = str14;
                        xlaVar.C = d2;
                        xlaVar.D = str15;
                        xlaVar.E = num18;
                        xlaVar.F = num19;
                        xlaVar.G = str32;
                        xlaVar.H = num14;
                        xlaVar.I = str30;
                        xlaVar.J = num17;
                        num20 = num17;
                        String str66 = str27;
                        xlaVar.K = str66;
                        str35 = str66;
                        Integer num40 = num16;
                        xlaVar.L = num40;
                        num21 = num40;
                        String str67 = str28;
                        xlaVar.M = str67;
                        str36 = str67;
                        za8 za8Var7 = za8Var2;
                        xlaVar.N = za8Var7;
                        za8Var3 = za8Var7;
                        xlaVar.T = 3;
                        str37 = str30;
                        num22 = num18;
                        objR = r(new ao9(this, str31, (ja3) null), xlaVar);
                        jc3Var2 = jc3Var;
                        if (objR == jc3Var2) {
                            return jc3Var2;
                        }
                        obj3 = objR;
                        str38 = str31;
                        jc3Var3 = jc3Var2;
                        num23 = num19;
                        str39 = str32;
                        str40 = str37;
                        num24 = num22;
                        str41 = (String) obj3;
                        if (str41 != null) {
                            return new oma(str41);
                        }
                        gu3 gu3Var = gu3.a;
                        String strB = gu3.B();
                        xlaVar.v = str38;
                        xlaVar.w = wh9Var4;
                        xlaVar.x = str29;
                        xlaVar.y = str34;
                        xlaVar.z = str33;
                        xlaVar.A = num7;
                        xlaVar.B = str14;
                        xlaVar.C = d2;
                        xlaVar.D = str15;
                        xlaVar.E = num24;
                        xlaVar.F = num23;
                        xlaVar.G = str39;
                        xlaVar.H = num14;
                        xlaVar.I = str40;
                        num25 = num23;
                        num26 = num20;
                        xlaVar.J = num26;
                        str42 = str35;
                        xlaVar.K = str42;
                        num27 = num21;
                        xlaVar.L = num27;
                        str43 = str36;
                        xlaVar.M = str43;
                        za8Var4 = za8Var3;
                        xlaVar.N = za8Var4;
                        xlaVar.O = strB;
                        xlaVar.T = 4;
                        str44 = strB;
                        ob8Var2 = ob8Var;
                        str45 = str39;
                        wh9Var5 = wh9Var4;
                        str46 = str29;
                        objM2 = leg.M0(xlaVar, new pu4(str38, null, (byte) 29), ob8Var2.a, true, false);
                        jc3Var4 = jc3Var3;
                        if (objM2 != jc3Var4) {
                            return jc3Var4;
                        }
                        str47 = str46;
                        str48 = str34;
                        str49 = str33;
                        num28 = num7;
                        str50 = str14;
                        num29 = num14;
                        d3 = d2;
                        str51 = str15;
                        str52 = str40;
                        num30 = num24;
                        str53 = str45;
                        za8Var5 = za8Var4;
                        str54 = str43;
                        num31 = num27;
                        str55 = str42;
                        num32 = num26;
                        num33 = num25;
                        wh9Var6 = wh9Var5;
                        String str68 = str44;
                        str56 = str38;
                        l = (Long) objM2;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        long j3 = jLongValue + 1;
                        pb8Var = new pb8(str56, wh9Var6, str47, str48, str49, num28, str50, d3, str51, (Integer) null, num30, num33, str68, j3, (String) null, str53, num29, str52, num32, false, str55, num31, str54, 1082369);
                        wh9Var7 = wh9Var6;
                        str57 = str47;
                        num34 = num30;
                        num35 = num33;
                        str58 = str68;
                        j = j3;
                        xlaVar.v = str56;
                        xlaVar.w = wh9Var7;
                        xlaVar.x = str57;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = num34;
                        xlaVar.F = num35;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = za8Var5;
                        xlaVar.O = str58;
                        xlaVar.P = pb8Var;
                        xlaVar.Q = j;
                        xlaVar.T = 5;
                        if (leg.M0(xlaVar, new it7((byte) 7, null, ob8Var2, pb8Var), ob8Var2.a, false, true) == jc3Var4) {
                            return jc3Var4;
                        }
                        wh9Var8 = wh9Var7;
                        pb8Var2 = pb8Var;
                        num36 = num34;
                        str59 = str57;
                        str60 = str56;
                        Objects.toString(wh9Var8);
                        xlaVar.v = str60;
                        xlaVar.w = wh9Var8;
                        xlaVar.x = str59;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = num36;
                        xlaVar.F = num35;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = za8Var5;
                        xlaVar.O = null;
                        xlaVar.P = pb8Var2;
                        xlaVar.Q = j;
                        xlaVar.T = 6;
                        objM1 = leg.M0(xlaVar, new ku4(str58, str60, null, (byte) 9), ya8Var.a, false, true);
                        if (objM1 != jc3Var4) {
                            objM1 = woi.a;
                        }
                        if (objM1 != jc3Var4) {
                            return jc3Var4;
                        }
                        num37 = num36;
                        nmaVar = this;
                        long j4 = j;
                        str61 = str60;
                        za8Var6 = za8Var5;
                        num38 = num35;
                        j2 = j4;
                        utg utgVar = nmaVar.e;
                        rmg rmgVar = rmg.H;
                        xlaVar.v = str61;
                        xlaVar.w = wh9Var8;
                        xlaVar.x = str59;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = num37;
                        xlaVar.F = num38;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = za8Var6;
                        xlaVar.O = null;
                        xlaVar.P = pb8Var2;
                        xlaVar.Q = j2;
                        xlaVar.T = 7;
                        tgd tgdVar2 = utgVar.a;
                        String str69 = str59;
                        wh9 wh9Var9 = wh9Var8;
                        ptg ptgVar = new ptg(utgVar, rmgVar, wh9Var9, str69, str61, null, (byte) 1);
                        str62 = str69;
                        objM2 = leg.M0(xlaVar, ptgVar, tgdVar2, false, true);
                        if (objM2 == jc3Var4) {
                            return jc3Var4;
                        }
                        if (((Number) objM2).intValue() == 0) {
                            str63 = za8Var6.c;
                            if (str63 == null) {
                                str63 = "0";
                            }
                            str64 = za8Var6.d;
                            if (str64 == null) {
                                str64 = "";
                            }
                            Integer num41 = num38;
                            Integer num42 = num37;
                            String str70 = str62;
                            String str71 = str63;
                            z38 z38Var = new z38(num42, num41, str61, str71, str64, wh9Var8.name(), str70);
                            bug bugVar = nmaVar.h;
                            wv0 wv0Var = nmaVar.a;
                            vtg vtgVar = new vtg(rmg.G, wh9Var8, str70, num42, num41, nmaVar.m.c(z38.Companion.serializer(), z38Var), null, null, null, 0L, null, null, null, null, false, 262017);
                            xlaVar.v = null;
                            xlaVar.w = null;
                            xlaVar.x = null;
                            xlaVar.y = null;
                            xlaVar.z = null;
                            xlaVar.A = null;
                            xlaVar.B = null;
                            xlaVar.C = null;
                            xlaVar.D = null;
                            xlaVar.E = null;
                            xlaVar.F = null;
                            xlaVar.G = null;
                            xlaVar.H = null;
                            xlaVar.I = null;
                            xlaVar.J = null;
                            xlaVar.K = null;
                            xlaVar.L = null;
                            xlaVar.M = null;
                            xlaVar.N = null;
                            xlaVar.O = null;
                            xlaVar.P = pb8Var2;
                            xlaVar.Q = j2;
                            xlaVar.T = 8;
                            objM2 = bugVar.b(wv0Var, vtgVar, xlaVar);
                            if (objM2 == jc3Var4) {
                                return jc3Var4;
                            }
                            ((Boolean) objM2).getClass();
                        }
                        return new pma(pb8Var2);
                    } catch (Exception e) {
                        e = e;
                        nmaVar = this;
                        nmaVar.l.c("Failed to add item to list", e);
                        return new oma(bjb.p("Failed to add item: ", e.getMessage()));
                    }
                case 1:
                    String str72 = xlaVar.M;
                    Integer num43 = xlaVar.L;
                    String str73 = xlaVar.K;
                    Integer num44 = xlaVar.J;
                    String str74 = xlaVar.I;
                    Integer num45 = xlaVar.H;
                    String str75 = xlaVar.G;
                    Integer num46 = xlaVar.F;
                    num8 = xlaVar.E;
                    String str76 = xlaVar.D;
                    Double d4 = xlaVar.C;
                    String str77 = xlaVar.B;
                    Integer num47 = xlaVar.A;
                    String str78 = xlaVar.z;
                    String str79 = xlaVar.y;
                    String str80 = xlaVar.x;
                    wh9 wh9Var10 = xlaVar.w;
                    str65 = xlaVar.v;
                    d26.N(objM2);
                    num9 = num46;
                    str15 = str76;
                    str18 = str72;
                    obj = objM2;
                    num11 = num43;
                    str17 = str73;
                    num10 = num44;
                    str19 = str75;
                    d2 = d4;
                    str13 = str78;
                    str12 = str79;
                    str11 = str80;
                    wh9Var2 = wh9Var10;
                    str16 = str74;
                    num12 = num45;
                    str14 = str77;
                    num7 = num47;
                    za8Var = (za8) obj;
                    if (za8Var == null) {
                        return new oma("List not found");
                    }
                    num13 = num12;
                    if (za8Var.p) {
                        return nmaVar.f("add to", str65);
                    }
                    if (xcg.X0(str11)) {
                        return new oma("Missing item id");
                    }
                    xlaVar.v = str65;
                    xlaVar.w = wh9Var2;
                    xlaVar.x = str11;
                    xlaVar.y = str12;
                    xlaVar.z = str13;
                    xlaVar.A = num7;
                    xlaVar.B = str14;
                    xlaVar.C = d2;
                    xlaVar.D = str15;
                    xlaVar.E = num8;
                    xlaVar.F = num9;
                    xlaVar.G = str19;
                    num14 = num13;
                    xlaVar.H = num14;
                    str20 = str65;
                    str21 = str16;
                    xlaVar.I = str21;
                    num15 = num10;
                    xlaVar.J = num15;
                    str22 = str17;
                    xlaVar.K = str22;
                    Integer num310 = num11;
                    xlaVar.L = num310;
                    num16 = num310;
                    str23 = str18;
                    xlaVar.M = str23;
                    xlaVar.N = za8Var;
                    xlaVar.T = 2;
                    wh9Var3 = wh9Var2;
                    tgd tgdVar3 = ob8Var3.a;
                    str24 = str11;
                    str25 = str12;
                    str26 = str19;
                    objM0 = leg.M0(xlaVar, new eb8(str20, ob8Var3, wh9Var3, str24, null, (byte) 0), tgdVar3, true, false);
                    if (objM0 == jc3Var5) {
                        return jc3Var5;
                    }
                    str27 = str22;
                    str28 = str23;
                    str29 = str24;
                    jc3Var = jc3Var5;
                    obj2 = objM0;
                    wh9Var4 = wh9Var3;
                    num17 = num15;
                    str30 = str21;
                    str31 = str20;
                    ob8Var = ob8Var3;
                    za8Var2 = za8Var;
                    num18 = num8;
                    num19 = num9;
                    str32 = str26;
                    str33 = str13;
                    str34 = str25;
                    if (((Boolean) obj2).booleanValue()) {
                        return new oma("Item already in list");
                    }
                    xlaVar.v = str31;
                    xlaVar.w = wh9Var4;
                    xlaVar.x = str29;
                    xlaVar.y = str34;
                    xlaVar.z = str33;
                    xlaVar.A = num7;
                    xlaVar.B = str14;
                    xlaVar.C = d2;
                    xlaVar.D = str15;
                    xlaVar.E = num18;
                    xlaVar.F = num19;
                    xlaVar.G = str32;
                    xlaVar.H = num14;
                    xlaVar.I = str30;
                    xlaVar.J = num17;
                    num20 = num17;
                    String str610 = str27;
                    xlaVar.K = str610;
                    str35 = str610;
                    Integer num48 = num16;
                    xlaVar.L = num48;
                    num21 = num48;
                    String str611 = str28;
                    xlaVar.M = str611;
                    str36 = str611;
                    za8 za8Var8 = za8Var2;
                    xlaVar.N = za8Var8;
                    za8Var3 = za8Var8;
                    xlaVar.T = 3;
                    str37 = str30;
                    num22 = num18;
                    objR = r(new ao9(this, str31, (ja3) null), xlaVar);
                    jc3Var2 = jc3Var;
                    if (objR == jc3Var2) {
                        return jc3Var2;
                    }
                    obj3 = objR;
                    str38 = str31;
                    jc3Var3 = jc3Var2;
                    num23 = num19;
                    str39 = str32;
                    str40 = str37;
                    num24 = num22;
                    str41 = (String) obj3;
                    if (str41 != null) {
                        return new oma(str41);
                    }
                    gu3 gu3Var2 = gu3.a;
                    String strB2 = gu3.B();
                    xlaVar.v = str38;
                    xlaVar.w = wh9Var4;
                    xlaVar.x = str29;
                    xlaVar.y = str34;
                    xlaVar.z = str33;
                    xlaVar.A = num7;
                    xlaVar.B = str14;
                    xlaVar.C = d2;
                    xlaVar.D = str15;
                    xlaVar.E = num24;
                    xlaVar.F = num23;
                    xlaVar.G = str39;
                    xlaVar.H = num14;
                    xlaVar.I = str40;
                    num25 = num23;
                    num26 = num20;
                    xlaVar.J = num26;
                    str42 = str35;
                    xlaVar.K = str42;
                    num27 = num21;
                    xlaVar.L = num27;
                    str43 = str36;
                    xlaVar.M = str43;
                    za8Var4 = za8Var3;
                    xlaVar.N = za8Var4;
                    xlaVar.O = strB2;
                    xlaVar.T = 4;
                    str44 = strB2;
                    ob8Var2 = ob8Var;
                    str45 = str39;
                    wh9Var5 = wh9Var4;
                    str46 = str29;
                    objM2 = leg.M0(xlaVar, new pu4(str38, null, (byte) 29), ob8Var2.a, true, false);
                    jc3Var4 = jc3Var3;
                    if (objM2 != jc3Var4) {
                        return jc3Var4;
                    }
                    str47 = str46;
                    str48 = str34;
                    str49 = str33;
                    num28 = num7;
                    str50 = str14;
                    num29 = num14;
                    d3 = d2;
                    str51 = str15;
                    str52 = str40;
                    num30 = num24;
                    str53 = str45;
                    za8Var5 = za8Var4;
                    str54 = str43;
                    num31 = num27;
                    str55 = str42;
                    num32 = num26;
                    num33 = num25;
                    wh9Var6 = wh9Var5;
                    String str612 = str44;
                    str56 = str38;
                    l = (Long) objM2;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    long j5 = jLongValue + 1;
                    pb8Var = new pb8(str56, wh9Var6, str47, str48, str49, num28, str50, d3, str51, (Integer) null, num30, num33, str612, j5, (String) null, str53, num29, str52, num32, false, str55, num31, str54, 1082369);
                    wh9Var7 = wh9Var6;
                    str57 = str47;
                    num34 = num30;
                    num35 = num33;
                    str58 = str612;
                    j = j5;
                    xlaVar.v = str56;
                    xlaVar.w = wh9Var7;
                    xlaVar.x = str57;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num34;
                    xlaVar.F = num35;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var5;
                    xlaVar.O = str58;
                    xlaVar.P = pb8Var;
                    xlaVar.Q = j;
                    xlaVar.T = 5;
                    if (leg.M0(xlaVar, new it7((byte) 7, null, ob8Var2, pb8Var), ob8Var2.a, false, true) == jc3Var4) {
                        return jc3Var4;
                    }
                    wh9Var8 = wh9Var7;
                    pb8Var2 = pb8Var;
                    num36 = num34;
                    str59 = str57;
                    str60 = str56;
                    Objects.toString(wh9Var8);
                    xlaVar.v = str60;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num36;
                    xlaVar.F = num35;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var5;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j;
                    xlaVar.T = 6;
                    objM1 = leg.M0(xlaVar, new ku4(str58, str60, null, (byte) 9), ya8Var.a, false, true);
                    if (objM1 != jc3Var4) {
                        objM1 = woi.a;
                    }
                    if (objM1 != jc3Var4) {
                        return jc3Var4;
                    }
                    num37 = num36;
                    nmaVar = this;
                    long j6 = j;
                    str61 = str60;
                    za8Var6 = za8Var5;
                    num38 = num35;
                    j2 = j6;
                    utg utgVar2 = nmaVar.e;
                    rmg rmgVar2 = rmg.H;
                    xlaVar.v = str61;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num37;
                    xlaVar.F = num38;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var6;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j2;
                    xlaVar.T = 7;
                    tgd tgdVar4 = utgVar2.a;
                    String str613 = str59;
                    wh9 wh9Var11 = wh9Var8;
                    ptg ptgVar2 = new ptg(utgVar2, rmgVar2, wh9Var11, str613, str61, null, (byte) 1);
                    str62 = str613;
                    objM2 = leg.M0(xlaVar, ptgVar2, tgdVar4, false, true);
                    if (objM2 == jc3Var4) {
                        return jc3Var4;
                    }
                    if (((Number) objM2).intValue() == 0) {
                        str63 = za8Var6.c;
                        if (str63 == null) {
                            str63 = "0";
                        }
                        str64 = za8Var6.d;
                        if (str64 == null) {
                            str64 = "";
                        }
                        Integer num49 = num38;
                        Integer num410 = num37;
                        String str710 = str62;
                        String str711 = str63;
                        z38 z38Var2 = new z38(num410, num49, str61, str711, str64, wh9Var8.name(), str710);
                        bug bugVar2 = nmaVar.h;
                        wv0 wv0Var2 = nmaVar.a;
                        vtg vtgVar2 = new vtg(rmg.G, wh9Var8, str710, num410, num49, nmaVar.m.c(z38.Companion.serializer(), z38Var2), null, null, null, 0L, null, null, null, null, false, 262017);
                        xlaVar.v = null;
                        xlaVar.w = null;
                        xlaVar.x = null;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = null;
                        xlaVar.F = null;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = null;
                        xlaVar.O = null;
                        xlaVar.P = pb8Var2;
                        xlaVar.Q = j2;
                        xlaVar.T = 8;
                        objM2 = bugVar2.b(wv0Var2, vtgVar2, xlaVar);
                        if (objM2 == jc3Var4) {
                            return jc3Var4;
                        }
                        ((Boolean) objM2).getClass();
                    }
                    return new pma(pb8Var2);
                case 2:
                    za8 za8Var9 = xlaVar.N;
                    String str81 = xlaVar.M;
                    Integer num50 = xlaVar.L;
                    String str82 = xlaVar.K;
                    Integer num51 = xlaVar.J;
                    String str83 = xlaVar.I;
                    Integer num52 = xlaVar.H;
                    String str84 = xlaVar.G;
                    num19 = xlaVar.F;
                    Integer num53 = xlaVar.E;
                    String str85 = xlaVar.D;
                    Double d5 = xlaVar.C;
                    String str86 = xlaVar.B;
                    Integer num54 = xlaVar.A;
                    String str87 = xlaVar.z;
                    String str88 = xlaVar.y;
                    String str89 = xlaVar.x;
                    wh9 wh9Var12 = xlaVar.w;
                    String str90 = xlaVar.v;
                    d26.N(objM2);
                    za8Var2 = za8Var9;
                    obj2 = objM2;
                    str28 = str81;
                    num16 = num50;
                    ya8Var = ya8Var;
                    str27 = str82;
                    ob8Var = ob8Var3;
                    str30 = str83;
                    jc3Var = jc3Var5;
                    num14 = num52;
                    num18 = num53;
                    d2 = d5;
                    str14 = str86;
                    str33 = str87;
                    str34 = str88;
                    str29 = str89;
                    wh9Var4 = wh9Var12;
                    str31 = str90;
                    num17 = num51;
                    str32 = str84;
                    str15 = str85;
                    num7 = num54;
                    if (((Boolean) obj2).booleanValue()) {
                        return new oma("Item already in list");
                    }
                    xlaVar.v = str31;
                    xlaVar.w = wh9Var4;
                    xlaVar.x = str29;
                    xlaVar.y = str34;
                    xlaVar.z = str33;
                    xlaVar.A = num7;
                    xlaVar.B = str14;
                    xlaVar.C = d2;
                    xlaVar.D = str15;
                    xlaVar.E = num18;
                    xlaVar.F = num19;
                    xlaVar.G = str32;
                    xlaVar.H = num14;
                    xlaVar.I = str30;
                    xlaVar.J = num17;
                    num20 = num17;
                    String str614 = str27;
                    xlaVar.K = str614;
                    str35 = str614;
                    Integer num411 = num16;
                    xlaVar.L = num411;
                    num21 = num411;
                    String str615 = str28;
                    xlaVar.M = str615;
                    str36 = str615;
                    za8 za8Var10 = za8Var2;
                    xlaVar.N = za8Var10;
                    za8Var3 = za8Var10;
                    xlaVar.T = 3;
                    str37 = str30;
                    num22 = num18;
                    objR = r(new ao9(this, str31, (ja3) null), xlaVar);
                    jc3Var2 = jc3Var;
                    if (objR == jc3Var2) {
                        return jc3Var2;
                    }
                    obj3 = objR;
                    str38 = str31;
                    jc3Var3 = jc3Var2;
                    num23 = num19;
                    str39 = str32;
                    str40 = str37;
                    num24 = num22;
                    str41 = (String) obj3;
                    if (str41 != null) {
                        return new oma(str41);
                    }
                    gu3 gu3Var3 = gu3.a;
                    String strB3 = gu3.B();
                    xlaVar.v = str38;
                    xlaVar.w = wh9Var4;
                    xlaVar.x = str29;
                    xlaVar.y = str34;
                    xlaVar.z = str33;
                    xlaVar.A = num7;
                    xlaVar.B = str14;
                    xlaVar.C = d2;
                    xlaVar.D = str15;
                    xlaVar.E = num24;
                    xlaVar.F = num23;
                    xlaVar.G = str39;
                    xlaVar.H = num14;
                    xlaVar.I = str40;
                    num25 = num23;
                    num26 = num20;
                    xlaVar.J = num26;
                    str42 = str35;
                    xlaVar.K = str42;
                    num27 = num21;
                    xlaVar.L = num27;
                    str43 = str36;
                    xlaVar.M = str43;
                    za8Var4 = za8Var3;
                    xlaVar.N = za8Var4;
                    xlaVar.O = strB3;
                    xlaVar.T = 4;
                    str44 = strB3;
                    ob8Var2 = ob8Var;
                    str45 = str39;
                    wh9Var5 = wh9Var4;
                    str46 = str29;
                    objM2 = leg.M0(xlaVar, new pu4(str38, null, (byte) 29), ob8Var2.a, true, false);
                    jc3Var4 = jc3Var3;
                    if (objM2 != jc3Var4) {
                        return jc3Var4;
                    }
                    str47 = str46;
                    str48 = str34;
                    str49 = str33;
                    num28 = num7;
                    str50 = str14;
                    num29 = num14;
                    d3 = d2;
                    str51 = str15;
                    str52 = str40;
                    num30 = num24;
                    str53 = str45;
                    za8Var5 = za8Var4;
                    str54 = str43;
                    num31 = num27;
                    str55 = str42;
                    num32 = num26;
                    num33 = num25;
                    wh9Var6 = wh9Var5;
                    String str616 = str44;
                    str56 = str38;
                    l = (Long) objM2;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    long j7 = jLongValue + 1;
                    pb8Var = new pb8(str56, wh9Var6, str47, str48, str49, num28, str50, d3, str51, (Integer) null, num30, num33, str616, j7, (String) null, str53, num29, str52, num32, false, str55, num31, str54, 1082369);
                    wh9Var7 = wh9Var6;
                    str57 = str47;
                    num34 = num30;
                    num35 = num33;
                    str58 = str616;
                    j = j7;
                    xlaVar.v = str56;
                    xlaVar.w = wh9Var7;
                    xlaVar.x = str57;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num34;
                    xlaVar.F = num35;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var5;
                    xlaVar.O = str58;
                    xlaVar.P = pb8Var;
                    xlaVar.Q = j;
                    xlaVar.T = 5;
                    if (leg.M0(xlaVar, new it7((byte) 7, null, ob8Var2, pb8Var), ob8Var2.a, false, true) == jc3Var4) {
                        return jc3Var4;
                    }
                    wh9Var8 = wh9Var7;
                    pb8Var2 = pb8Var;
                    num36 = num34;
                    str59 = str57;
                    str60 = str56;
                    Objects.toString(wh9Var8);
                    xlaVar.v = str60;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num36;
                    xlaVar.F = num35;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var5;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j;
                    xlaVar.T = 6;
                    objM1 = leg.M0(xlaVar, new ku4(str58, str60, null, (byte) 9), ya8Var.a, false, true);
                    if (objM1 != jc3Var4) {
                        objM1 = woi.a;
                    }
                    if (objM1 != jc3Var4) {
                        return jc3Var4;
                    }
                    num37 = num36;
                    nmaVar = this;
                    long j8 = j;
                    str61 = str60;
                    za8Var6 = za8Var5;
                    num38 = num35;
                    j2 = j8;
                    utg utgVar3 = nmaVar.e;
                    rmg rmgVar3 = rmg.H;
                    xlaVar.v = str61;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num37;
                    xlaVar.F = num38;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var6;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j2;
                    xlaVar.T = 7;
                    tgd tgdVar5 = utgVar3.a;
                    String str617 = str59;
                    wh9 wh9Var13 = wh9Var8;
                    ptg ptgVar3 = new ptg(utgVar3, rmgVar3, wh9Var13, str617, str61, null, (byte) 1);
                    str62 = str617;
                    objM2 = leg.M0(xlaVar, ptgVar3, tgdVar5, false, true);
                    if (objM2 == jc3Var4) {
                        return jc3Var4;
                    }
                    if (((Number) objM2).intValue() == 0) {
                        str63 = za8Var6.c;
                        if (str63 == null) {
                            str63 = "0";
                        }
                        str64 = za8Var6.d;
                        if (str64 == null) {
                            str64 = "";
                        }
                        Integer num412 = num38;
                        Integer num413 = num37;
                        String str712 = str62;
                        String str713 = str63;
                        z38 z38Var3 = new z38(num413, num412, str61, str713, str64, wh9Var8.name(), str712);
                        bug bugVar3 = nmaVar.h;
                        wv0 wv0Var3 = nmaVar.a;
                        vtg vtgVar3 = new vtg(rmg.G, wh9Var8, str712, num413, num412, nmaVar.m.c(z38.Companion.serializer(), z38Var3), null, null, null, 0L, null, null, null, null, false, 262017);
                        xlaVar.v = null;
                        xlaVar.w = null;
                        xlaVar.x = null;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = null;
                        xlaVar.F = null;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = null;
                        xlaVar.O = null;
                        xlaVar.P = pb8Var2;
                        xlaVar.Q = j2;
                        xlaVar.T = 8;
                        objM2 = bugVar3.b(wv0Var3, vtgVar3, xlaVar);
                        if (objM2 == jc3Var4) {
                            return jc3Var4;
                        }
                        ((Boolean) objM2).getClass();
                    }
                    return new pma(pb8Var2);
                case 3:
                    za8 za8Var11 = xlaVar.N;
                    String str91 = xlaVar.M;
                    Integer num55 = xlaVar.L;
                    String str92 = xlaVar.K;
                    Integer num56 = xlaVar.J;
                    String str93 = xlaVar.I;
                    Integer num57 = xlaVar.H;
                    String str94 = xlaVar.G;
                    Integer num58 = xlaVar.F;
                    num24 = xlaVar.E;
                    String str95 = xlaVar.D;
                    Double d6 = xlaVar.C;
                    String str96 = xlaVar.B;
                    Integer num59 = xlaVar.A;
                    String str97 = xlaVar.z;
                    String str98 = xlaVar.y;
                    String str99 = xlaVar.x;
                    wh9 wh9Var14 = xlaVar.w;
                    str38 = xlaVar.v;
                    d26.N(objM2);
                    za8Var3 = za8Var11;
                    obj3 = objM2;
                    str36 = str91;
                    num21 = num55;
                    ya8Var = ya8Var;
                    str35 = str92;
                    ob8Var = ob8Var3;
                    num20 = num56;
                    jc3Var3 = jc3Var5;
                    num14 = num57;
                    str39 = str94;
                    num23 = num58;
                    str15 = str95;
                    d2 = d6;
                    num7 = num59;
                    str33 = str97;
                    str34 = str98;
                    str29 = str99;
                    wh9Var4 = wh9Var14;
                    str40 = str93;
                    str14 = str96;
                    str41 = (String) obj3;
                    if (str41 != null) {
                        return new oma(str41);
                    }
                    gu3 gu3Var4 = gu3.a;
                    String strB4 = gu3.B();
                    xlaVar.v = str38;
                    xlaVar.w = wh9Var4;
                    xlaVar.x = str29;
                    xlaVar.y = str34;
                    xlaVar.z = str33;
                    xlaVar.A = num7;
                    xlaVar.B = str14;
                    xlaVar.C = d2;
                    xlaVar.D = str15;
                    xlaVar.E = num24;
                    xlaVar.F = num23;
                    xlaVar.G = str39;
                    xlaVar.H = num14;
                    xlaVar.I = str40;
                    num25 = num23;
                    num26 = num20;
                    xlaVar.J = num26;
                    str42 = str35;
                    xlaVar.K = str42;
                    num27 = num21;
                    xlaVar.L = num27;
                    str43 = str36;
                    xlaVar.M = str43;
                    za8Var4 = za8Var3;
                    xlaVar.N = za8Var4;
                    xlaVar.O = strB4;
                    xlaVar.T = 4;
                    str44 = strB4;
                    ob8Var2 = ob8Var;
                    str45 = str39;
                    wh9Var5 = wh9Var4;
                    str46 = str29;
                    objM2 = leg.M0(xlaVar, new pu4(str38, null, (byte) 29), ob8Var2.a, true, false);
                    jc3Var4 = jc3Var3;
                    if (objM2 != jc3Var4) {
                        return jc3Var4;
                    }
                    str47 = str46;
                    str48 = str34;
                    str49 = str33;
                    num28 = num7;
                    str50 = str14;
                    num29 = num14;
                    d3 = d2;
                    str51 = str15;
                    str52 = str40;
                    num30 = num24;
                    str53 = str45;
                    za8Var5 = za8Var4;
                    str54 = str43;
                    num31 = num27;
                    str55 = str42;
                    num32 = num26;
                    num33 = num25;
                    wh9Var6 = wh9Var5;
                    String str618 = str44;
                    str56 = str38;
                    l = (Long) objM2;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    long j9 = jLongValue + 1;
                    pb8Var = new pb8(str56, wh9Var6, str47, str48, str49, num28, str50, d3, str51, (Integer) null, num30, num33, str618, j9, (String) null, str53, num29, str52, num32, false, str55, num31, str54, 1082369);
                    wh9Var7 = wh9Var6;
                    str57 = str47;
                    num34 = num30;
                    num35 = num33;
                    str58 = str618;
                    j = j9;
                    xlaVar.v = str56;
                    xlaVar.w = wh9Var7;
                    xlaVar.x = str57;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num34;
                    xlaVar.F = num35;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var5;
                    xlaVar.O = str58;
                    xlaVar.P = pb8Var;
                    xlaVar.Q = j;
                    xlaVar.T = 5;
                    if (leg.M0(xlaVar, new it7((byte) 7, null, ob8Var2, pb8Var), ob8Var2.a, false, true) == jc3Var4) {
                        return jc3Var4;
                    }
                    wh9Var8 = wh9Var7;
                    pb8Var2 = pb8Var;
                    num36 = num34;
                    str59 = str57;
                    str60 = str56;
                    Objects.toString(wh9Var8);
                    xlaVar.v = str60;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num36;
                    xlaVar.F = num35;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var5;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j;
                    xlaVar.T = 6;
                    objM1 = leg.M0(xlaVar, new ku4(str58, str60, null, (byte) 9), ya8Var.a, false, true);
                    if (objM1 != jc3Var4) {
                        objM1 = woi.a;
                    }
                    if (objM1 != jc3Var4) {
                        return jc3Var4;
                    }
                    num37 = num36;
                    nmaVar = this;
                    long j10 = j;
                    str61 = str60;
                    za8Var6 = za8Var5;
                    num38 = num35;
                    j2 = j10;
                    utg utgVar4 = nmaVar.e;
                    rmg rmgVar4 = rmg.H;
                    xlaVar.v = str61;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num37;
                    xlaVar.F = num38;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var6;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j2;
                    xlaVar.T = 7;
                    tgd tgdVar6 = utgVar4.a;
                    String str619 = str59;
                    wh9 wh9Var15 = wh9Var8;
                    ptg ptgVar4 = new ptg(utgVar4, rmgVar4, wh9Var15, str619, str61, null, (byte) 1);
                    str62 = str619;
                    objM2 = leg.M0(xlaVar, ptgVar4, tgdVar6, false, true);
                    if (objM2 == jc3Var4) {
                        return jc3Var4;
                    }
                    if (((Number) objM2).intValue() == 0) {
                        str63 = za8Var6.c;
                        if (str63 == null) {
                            str63 = "0";
                        }
                        str64 = za8Var6.d;
                        if (str64 == null) {
                            str64 = "";
                        }
                        Integer num414 = num38;
                        Integer num415 = num37;
                        String str714 = str62;
                        String str715 = str63;
                        z38 z38Var4 = new z38(num415, num414, str61, str715, str64, wh9Var8.name(), str714);
                        bug bugVar4 = nmaVar.h;
                        wv0 wv0Var4 = nmaVar.a;
                        vtg vtgVar4 = new vtg(rmg.G, wh9Var8, str714, num415, num414, nmaVar.m.c(z38.Companion.serializer(), z38Var4), null, null, null, 0L, null, null, null, null, false, 262017);
                        xlaVar.v = null;
                        xlaVar.w = null;
                        xlaVar.x = null;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = null;
                        xlaVar.F = null;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = null;
                        xlaVar.O = null;
                        xlaVar.P = pb8Var2;
                        xlaVar.Q = j2;
                        xlaVar.T = 8;
                        objM2 = bugVar4.b(wv0Var4, vtgVar4, xlaVar);
                        if (objM2 == jc3Var4) {
                            return jc3Var4;
                        }
                        ((Boolean) objM2).getClass();
                    }
                    return new pma(pb8Var2);
                case 4:
                    String str100 = xlaVar.O;
                    za8 za8Var12 = xlaVar.N;
                    String str101 = xlaVar.M;
                    Integer num60 = xlaVar.L;
                    String str102 = xlaVar.K;
                    Integer num61 = xlaVar.J;
                    String str103 = xlaVar.I;
                    Integer num62 = xlaVar.H;
                    String str104 = xlaVar.G;
                    Integer num63 = xlaVar.F;
                    str44 = str100;
                    Integer num64 = xlaVar.E;
                    String str105 = xlaVar.D;
                    Double d7 = xlaVar.C;
                    String str106 = xlaVar.B;
                    Integer num65 = xlaVar.A;
                    String str107 = xlaVar.z;
                    String str108 = xlaVar.y;
                    String str109 = xlaVar.x;
                    wh9 wh9Var16 = xlaVar.w;
                    str38 = xlaVar.v;
                    d26.N(objM2);
                    num30 = num64;
                    str51 = str105;
                    d3 = d7;
                    str50 = str106;
                    num28 = num65;
                    str49 = str107;
                    str48 = str108;
                    str47 = str109;
                    wh9Var6 = wh9Var16;
                    str54 = str101;
                    ya8Var = ya8Var;
                    num31 = num60;
                    ob8Var2 = ob8Var3;
                    num33 = num63;
                    str55 = str102;
                    num32 = num61;
                    str52 = str103;
                    num29 = num62;
                    str53 = str104;
                    za8Var5 = za8Var12;
                    jc3Var4 = jc3Var5;
                    String str6110 = str44;
                    str56 = str38;
                    l = (Long) objM2;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    long j11 = jLongValue + 1;
                    pb8Var = new pb8(str56, wh9Var6, str47, str48, str49, num28, str50, d3, str51, (Integer) null, num30, num33, str6110, j11, (String) null, str53, num29, str52, num32, false, str55, num31, str54, 1082369);
                    wh9Var7 = wh9Var6;
                    str57 = str47;
                    num34 = num30;
                    num35 = num33;
                    str58 = str6110;
                    j = j11;
                    xlaVar.v = str56;
                    xlaVar.w = wh9Var7;
                    xlaVar.x = str57;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num34;
                    xlaVar.F = num35;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var5;
                    xlaVar.O = str58;
                    xlaVar.P = pb8Var;
                    xlaVar.Q = j;
                    xlaVar.T = 5;
                    if (leg.M0(xlaVar, new it7((byte) 7, null, ob8Var2, pb8Var), ob8Var2.a, false, true) == jc3Var4) {
                        return jc3Var4;
                    }
                    wh9Var8 = wh9Var7;
                    pb8Var2 = pb8Var;
                    num36 = num34;
                    str59 = str57;
                    str60 = str56;
                    Objects.toString(wh9Var8);
                    xlaVar.v = str60;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num36;
                    xlaVar.F = num35;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var5;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j;
                    xlaVar.T = 6;
                    objM1 = leg.M0(xlaVar, new ku4(str58, str60, null, (byte) 9), ya8Var.a, false, true);
                    if (objM1 != jc3Var4) {
                        objM1 = woi.a;
                    }
                    if (objM1 != jc3Var4) {
                        return jc3Var4;
                    }
                    num37 = num36;
                    nmaVar = this;
                    long j12 = j;
                    str61 = str60;
                    za8Var6 = za8Var5;
                    num38 = num35;
                    j2 = j12;
                    utg utgVar5 = nmaVar.e;
                    rmg rmgVar5 = rmg.H;
                    xlaVar.v = str61;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num37;
                    xlaVar.F = num38;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var6;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j2;
                    xlaVar.T = 7;
                    tgd tgdVar7 = utgVar5.a;
                    String str6111 = str59;
                    wh9 wh9Var17 = wh9Var8;
                    ptg ptgVar5 = new ptg(utgVar5, rmgVar5, wh9Var17, str6111, str61, null, (byte) 1);
                    str62 = str6111;
                    objM2 = leg.M0(xlaVar, ptgVar5, tgdVar7, false, true);
                    if (objM2 == jc3Var4) {
                        return jc3Var4;
                    }
                    if (((Number) objM2).intValue() == 0) {
                        str63 = za8Var6.c;
                        if (str63 == null) {
                            str63 = "0";
                        }
                        str64 = za8Var6.d;
                        if (str64 == null) {
                            str64 = "";
                        }
                        Integer num416 = num38;
                        Integer num417 = num37;
                        String str716 = str62;
                        String str717 = str63;
                        z38 z38Var5 = new z38(num417, num416, str61, str717, str64, wh9Var8.name(), str716);
                        bug bugVar5 = nmaVar.h;
                        wv0 wv0Var5 = nmaVar.a;
                        vtg vtgVar5 = new vtg(rmg.G, wh9Var8, str716, num417, num416, nmaVar.m.c(z38.Companion.serializer(), z38Var5), null, null, null, 0L, null, null, null, null, false, 262017);
                        xlaVar.v = null;
                        xlaVar.w = null;
                        xlaVar.x = null;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = null;
                        xlaVar.F = null;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = null;
                        xlaVar.O = null;
                        xlaVar.P = pb8Var2;
                        xlaVar.Q = j2;
                        xlaVar.T = 8;
                        objM2 = bugVar5.b(wv0Var5, vtgVar5, xlaVar);
                        if (objM2 == jc3Var4) {
                            return jc3Var4;
                        }
                        ((Boolean) objM2).getClass();
                    }
                    return new pma(pb8Var2);
                case 5:
                    long j13 = xlaVar.Q;
                    pb8Var2 = xlaVar.P;
                    str58 = xlaVar.O;
                    za8Var5 = xlaVar.N;
                    num35 = xlaVar.F;
                    Integer num66 = xlaVar.E;
                    String str110 = xlaVar.x;
                    wh9 wh9Var18 = xlaVar.w;
                    str60 = xlaVar.v;
                    d26.N(objM2);
                    ya8Var = ya8Var;
                    num36 = num66;
                    str59 = str110;
                    j = j13;
                    wh9Var8 = wh9Var18;
                    jc3Var4 = jc3Var5;
                    Objects.toString(wh9Var8);
                    xlaVar.v = str60;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num36;
                    xlaVar.F = num35;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var5;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j;
                    xlaVar.T = 6;
                    objM1 = leg.M0(xlaVar, new ku4(str58, str60, null, (byte) 9), ya8Var.a, false, true);
                    if (objM1 != jc3Var4) {
                        objM1 = woi.a;
                    }
                    if (objM1 != jc3Var4) {
                        return jc3Var4;
                    }
                    num37 = num36;
                    nmaVar = this;
                    long j14 = j;
                    str61 = str60;
                    za8Var6 = za8Var5;
                    num38 = num35;
                    j2 = j14;
                    utg utgVar6 = nmaVar.e;
                    rmg rmgVar6 = rmg.H;
                    xlaVar.v = str61;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num37;
                    xlaVar.F = num38;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var6;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j2;
                    xlaVar.T = 7;
                    tgd tgdVar8 = utgVar6.a;
                    String str6112 = str59;
                    wh9 wh9Var19 = wh9Var8;
                    ptg ptgVar6 = new ptg(utgVar6, rmgVar6, wh9Var19, str6112, str61, null, (byte) 1);
                    str62 = str6112;
                    objM2 = leg.M0(xlaVar, ptgVar6, tgdVar8, false, true);
                    if (objM2 == jc3Var4) {
                        return jc3Var4;
                    }
                    if (((Number) objM2).intValue() == 0) {
                        str63 = za8Var6.c;
                        if (str63 == null) {
                            str63 = "0";
                        }
                        str64 = za8Var6.d;
                        if (str64 == null) {
                            str64 = "";
                        }
                        Integer num418 = num38;
                        Integer num419 = num37;
                        String str718 = str62;
                        String str719 = str63;
                        z38 z38Var6 = new z38(num419, num418, str61, str719, str64, wh9Var8.name(), str718);
                        bug bugVar6 = nmaVar.h;
                        wv0 wv0Var6 = nmaVar.a;
                        vtg vtgVar6 = new vtg(rmg.G, wh9Var8, str718, num419, num418, nmaVar.m.c(z38.Companion.serializer(), z38Var6), null, null, null, 0L, null, null, null, null, false, 262017);
                        xlaVar.v = null;
                        xlaVar.w = null;
                        xlaVar.x = null;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = null;
                        xlaVar.F = null;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = null;
                        xlaVar.O = null;
                        xlaVar.P = pb8Var2;
                        xlaVar.Q = j2;
                        xlaVar.T = 8;
                        objM2 = bugVar6.b(wv0Var6, vtgVar6, xlaVar);
                        if (objM2 == jc3Var4) {
                            return jc3Var4;
                        }
                        ((Boolean) objM2).getClass();
                    }
                    return new pma(pb8Var2);
                case 6:
                    j2 = xlaVar.Q;
                    pb8Var2 = xlaVar.P;
                    za8 za8Var13 = xlaVar.N;
                    Integer num67 = xlaVar.F;
                    num37 = xlaVar.E;
                    str59 = xlaVar.x;
                    wh9Var8 = xlaVar.w;
                    str61 = xlaVar.v;
                    d26.N(objM2);
                    num38 = num67;
                    za8Var6 = za8Var13;
                    jc3Var4 = jc3Var5;
                    utg utgVar7 = nmaVar.e;
                    rmg rmgVar7 = rmg.H;
                    xlaVar.v = str61;
                    xlaVar.w = wh9Var8;
                    xlaVar.x = str59;
                    xlaVar.y = null;
                    xlaVar.z = null;
                    xlaVar.A = null;
                    xlaVar.B = null;
                    xlaVar.C = null;
                    xlaVar.D = null;
                    xlaVar.E = num37;
                    xlaVar.F = num38;
                    xlaVar.G = null;
                    xlaVar.H = null;
                    xlaVar.I = null;
                    xlaVar.J = null;
                    xlaVar.K = null;
                    xlaVar.L = null;
                    xlaVar.M = null;
                    xlaVar.N = za8Var6;
                    xlaVar.O = null;
                    xlaVar.P = pb8Var2;
                    xlaVar.Q = j2;
                    xlaVar.T = 7;
                    tgd tgdVar9 = utgVar7.a;
                    String str6113 = str59;
                    wh9 wh9Var110 = wh9Var8;
                    ptg ptgVar7 = new ptg(utgVar7, rmgVar7, wh9Var110, str6113, str61, null, (byte) 1);
                    str62 = str6113;
                    objM2 = leg.M0(xlaVar, ptgVar7, tgdVar9, false, true);
                    if (objM2 == jc3Var4) {
                        return jc3Var4;
                    }
                    if (((Number) objM2).intValue() == 0) {
                        str63 = za8Var6.c;
                        if (str63 == null) {
                            str63 = "0";
                        }
                        str64 = za8Var6.d;
                        if (str64 == null) {
                            str64 = "";
                        }
                        Integer num4110 = num38;
                        Integer num4111 = num37;
                        String str7110 = str62;
                        String str7111 = str63;
                        z38 z38Var7 = new z38(num4111, num4110, str61, str7111, str64, wh9Var8.name(), str7110);
                        bug bugVar7 = nmaVar.h;
                        wv0 wv0Var7 = nmaVar.a;
                        vtg vtgVar7 = new vtg(rmg.G, wh9Var8, str7110, num4111, num4110, nmaVar.m.c(z38.Companion.serializer(), z38Var7), null, null, null, 0L, null, null, null, null, false, 262017);
                        xlaVar.v = null;
                        xlaVar.w = null;
                        xlaVar.x = null;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = null;
                        xlaVar.F = null;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = null;
                        xlaVar.O = null;
                        xlaVar.P = pb8Var2;
                        xlaVar.Q = j2;
                        xlaVar.T = 8;
                        objM2 = bugVar7.b(wv0Var7, vtgVar7, xlaVar);
                        if (objM2 == jc3Var4) {
                            return jc3Var4;
                        }
                        ((Boolean) objM2).getClass();
                    }
                    return new pma(pb8Var2);
                case 7:
                    long j15 = xlaVar.Q;
                    pb8Var2 = xlaVar.P;
                    za8Var6 = xlaVar.N;
                    num38 = xlaVar.F;
                    num37 = xlaVar.E;
                    str62 = xlaVar.x;
                    wh9 wh9Var20 = xlaVar.w;
                    String str111 = xlaVar.v;
                    d26.N(objM2);
                    wh9Var8 = wh9Var20;
                    jc3Var4 = jc3Var5;
                    str61 = str111;
                    j2 = j15;
                    if (((Number) objM2).intValue() == 0) {
                        str63 = za8Var6.c;
                        if (str63 == null) {
                            str63 = "0";
                        }
                        str64 = za8Var6.d;
                        if (str64 == null) {
                            str64 = "";
                        }
                        Integer num4112 = num38;
                        Integer num4113 = num37;
                        String str7112 = str62;
                        String str7113 = str63;
                        z38 z38Var8 = new z38(num4113, num4112, str61, str7113, str64, wh9Var8.name(), str7112);
                        bug bugVar8 = nmaVar.h;
                        wv0 wv0Var8 = nmaVar.a;
                        vtg vtgVar8 = new vtg(rmg.G, wh9Var8, str7112, num4113, num4112, nmaVar.m.c(z38.Companion.serializer(), z38Var8), null, null, null, 0L, null, null, null, null, false, 262017);
                        xlaVar.v = null;
                        xlaVar.w = null;
                        xlaVar.x = null;
                        xlaVar.y = null;
                        xlaVar.z = null;
                        xlaVar.A = null;
                        xlaVar.B = null;
                        xlaVar.C = null;
                        xlaVar.D = null;
                        xlaVar.E = null;
                        xlaVar.F = null;
                        xlaVar.G = null;
                        xlaVar.H = null;
                        xlaVar.I = null;
                        xlaVar.J = null;
                        xlaVar.K = null;
                        xlaVar.L = null;
                        xlaVar.M = null;
                        xlaVar.N = null;
                        xlaVar.O = null;
                        xlaVar.P = pb8Var2;
                        xlaVar.Q = j2;
                        xlaVar.T = 8;
                        objM2 = bugVar8.b(wv0Var8, vtgVar8, xlaVar);
                        if (objM2 == jc3Var4) {
                            return jc3Var4;
                        }
                        ((Boolean) objM2).getClass();
                    }
                    return new pma(pb8Var2);
                case 8:
                    pb8Var2 = xlaVar.P;
                    d26.N(objM2);
                    ((Boolean) objM2).getClass();
                    return new pma(pb8Var2);
                default:
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e5 A[Catch: Exception -> 0x01e4, TryCatch #0 {Exception -> 0x01e4, blocks: (B:15:0x003e, B:75:0x01c7, B:20:0x004f, B:64:0x018f, B:71:0x01a1, B:67:0x0195, B:70:0x019c, B:23:0x0065, B:51:0x0124, B:53:0x012c, B:46:0x00df, B:48:0x00e5, B:55:0x0131, B:56:0x0142, B:58:0x0148, B:60:0x0162, B:61:0x0166, B:26:0x006e, B:31:0x008a, B:33:0x008e, B:35:0x0096, B:37:0x009a, B:39:0x00a1, B:40:0x00af, B:42:0x00b5, B:44:0x00cf, B:45:0x00d3, B:29:0x007a), top: B:83:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0120  */
    /* JADX WARN: Code duplicated, block: B:53:0x012c A[Catch: Exception -> 0x01e4, TryCatch #0 {Exception -> 0x01e4, blocks: (B:15:0x003e, B:75:0x01c7, B:20:0x004f, B:64:0x018f, B:71:0x01a1, B:67:0x0195, B:70:0x019c, B:23:0x0065, B:51:0x0124, B:53:0x012c, B:46:0x00df, B:48:0x00e5, B:55:0x0131, B:56:0x0142, B:58:0x0148, B:60:0x0162, B:61:0x0166, B:26:0x006e, B:31:0x008a, B:33:0x008e, B:35:0x0096, B:37:0x009a, B:39:0x00a1, B:40:0x00af, B:42:0x00b5, B:44:0x00cf, B:45:0x00d3, B:29:0x007a), top: B:83:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0120 -> B:51:0x0124). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.la3 r25, java.lang.String r26, java.util.List r27) {
        /*
            Method dump skipped, instruction units count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nma.b(la3, java.lang.String, java.util.List):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        ama amaVar;
        int iIntValue;
        int i;
        if (la3Var instanceof ama) {
            amaVar = (ama) la3Var;
            int i2 = amaVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                amaVar.y = i2 - Integer.MIN_VALUE;
            } else {
                amaVar = new ama(this, la3Var);
            }
        } else {
            amaVar = new ama(this, la3Var);
        }
        Object objM0 = amaVar.w;
        int i3 = amaVar.y;
        ja3 ja3Var = null;
        byte b = 1;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objM0);
            amaVar.y = 1;
            objM0 = leg.M0(amaVar, new db8(ja3Var, b), this.d.a, false, true);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            d26.N(objM0);
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = amaVar.v;
            d26.N(objM0);
        }
        iIntValue = i;
        return new Integer(iIntValue);
        iIntValue = ((Number) objM0).intValue();
        if (iIntValue > 0) {
            amaVar.v = iIntValue;
            amaVar.y = 2;
            if (this.c.g(amaVar) != jc3Var) {
                i = iIntValue;
                iIntValue = i;
            }
            return jc3Var;
        }
        return new Integer(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x01ad, code lost:
    
        if (r0 == r9) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.la3 r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, boolean r44, boolean r45) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nma.d(la3, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ea, code lost:
    
        if (r5.a(r3, r2) == r11) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r31, defpackage.la3 r32) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nma.e(java.lang.String, la3):java.lang.Object");
    }

    public final oma f(String str, String str2) {
        leg.X0(this.l.a, null, bjb.q("Refusing to ", str, " dynamic list ", str2, " — it is maintained by the backend"), false);
        return new oma("error_list_read_only");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var, wh9 wh9Var, String str) {
        ema emaVar;
        if (la3Var instanceof ema) {
            emaVar = (ema) la3Var;
            int i = emaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                emaVar.x = i - Integer.MIN_VALUE;
            } else {
                emaVar = new ema(this, la3Var);
            }
        } else {
            emaVar = new ema(this, la3Var);
        }
        Object objM0 = emaVar.v;
        int i2 = emaVar.x;
        if (i2 == 0) {
            d26.N(objM0);
            emaVar.x = 1;
            ob8 ob8Var = this.d;
            objM0 = leg.M0(emaVar, new hb8(ob8Var, wh9Var, str, null, (byte) 0), ob8Var.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM0);
        }
        return ql2.D1((Iterable) objM0);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007f -> B:24:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(java.util.ArrayList r9, int r10, defpackage.ja3 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.fma
            if (r0 == 0) goto L13
            r0 = r11
            fma r0 = (defpackage.fma) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            fma r0 = new fma
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.A
            int r1 = r0.C
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L36
            if (r1 != r3) goto L30
            byte r9 = r0.z
            java.lang.Object r10 = r0.y
            java.util.LinkedHashMap r1 = r0.x
            java.util.Iterator r4 = r0.w
            java.util.LinkedHashMap r5 = r0.v
            defpackage.d26.N(r11)
            goto L83
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r2
        L36:
            defpackage.d26.N(r11)
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r1 = 10
            int r1 = defpackage.rl2.t0(r9, r1)
            int r1 = defpackage.kk8.Q(r1)
            r4 = 16
            if (r1 >= r4) goto L4a
            r1 = r4
        L4a:
            r11.<init>(r1)
            java.util.Iterator r9 = r9.iterator()
            r4 = r9
            r1 = r11
        L53:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L8b
            java.lang.Object r9 = r4.next()
            r11 = r9
            java.lang.String r11 = (java.lang.String) r11
            r0.v = r1
            r0.w = r4
            r0.x = r1
            r0.y = r9
            r0.z = r10
            r0.C = r3
            ob8 r5 = r8.d
            tgd r6 = r5.a
            ij0 r7 = new ij0
            r7.<init>(r11, r10, r5, r2)
            r11 = 0
            java.lang.Object r11 = defpackage.leg.M0(r0, r7, r6, r3, r11)
            jc3 r5 = defpackage.jc3.q
            if (r11 != r5) goto L7f
            return r5
        L7f:
            r5 = r10
            r10 = r9
            r9 = r5
            r5 = r1
        L83:
            java.util.List r11 = (java.util.List) r11
            r1.put(r10, r11)
            r10 = r9
            r1 = r5
            goto L53
        L8b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nma.h(java.util.ArrayList, int, ja3):java.lang.Object");
    }

    public final c83 i(wh9 wh9Var, String str) {
        str.getClass();
        ob8 ob8Var = this.d;
        ob8Var.getClass();
        return jn4.D(ob8Var.a, new String[]{"local_list_items", "local_lists"}, new hb8(ob8Var, wh9Var, str, null, (byte) 1));
    }

    public final c83 j(String str) {
        str.getClass();
        ya8 ya8Var = this.c;
        ya8Var.getClass();
        return jn4.D(ya8Var.a, new String[]{"local_lists"}, new pu4(str, null, (byte) 25));
    }

    public final c83 k() {
        return jn4.D(this.c.a, new String[]{"local_lists"}, new p90(2, null, (byte) 13));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(List list, la3 la3Var) {
        gma gmaVar;
        Object objC;
        Map mapP;
        if (la3Var instanceof gma) {
            gmaVar = (gma) la3Var;
            int i = gmaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                gmaVar.y = i - Integer.MIN_VALUE;
            } else {
                gmaVar = new gma(this, la3Var);
            }
        } else {
            gmaVar = new gma(this, la3Var);
        }
        Object obj = gmaVar.w;
        int i2 = gmaVar.y;
        cd9 cd9Var = this.k;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                Map mapP2 = p(list, wh9.t);
                mapP = p(list, wh9.u);
                if (!mapP2.isEmpty()) {
                    List listY1 = ql2.y1(mapP2.keySet());
                    gmaVar.v = mapP;
                    gmaVar.y = 1;
                    if (cd9Var.g(listY1, mapP2, gmaVar) != obj2) {
                    }
                }
                return obj2;
            }
            if (i2 == 1) {
                mapP = gmaVar.v;
                d26.N(obj);
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            gmaVar.v = null;
            gmaVar.y = 3;
            objC = c(gmaVar);
            if (objC == obj2) {
                return obj2;
            }
            return objC;
            if (mapP.isEmpty()) {
                gmaVar.v = null;
                gmaVar.y = 3;
                objC = c(gmaVar);
                if (objC == obj2) {
                    return objC;
                }
            } else {
                List listY2 = ql2.y1(mapP.keySet());
                gmaVar.v = null;
                gmaVar.y = 2;
                if (cd9Var.h(listY2, mapP, gmaVar) != obj2) {
                    gmaVar.v = null;
                    gmaVar.y = 3;
                    objC = c(gmaVar);
                    if (objC == obj2) {
                        return objC;
                    }
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.l.a, null, bjb.p("List poster fetch failed: ", e2.getMessage()), false);
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f7 A[Catch: Exception -> 0x01d7, TryCatch #0 {Exception -> 0x01d7, blocks: (B:15:0x003b, B:68:0x01d1, B:20:0x004c, B:63:0x01ae, B:23:0x005b, B:56:0x016a, B:58:0x0180, B:26:0x006a, B:45:0x00ef, B:47:0x00f7, B:50:0x00ff, B:53:0x0107, B:29:0x007b, B:34:0x009b, B:36:0x009f, B:38:0x00a7, B:40:0x00ab, B:42:0x00b2, B:32:0x0089), top: B:73:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:55:0x0165  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01ce, code lost:
    
        if (r0 == r14) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.la3 r43, defpackage.wh9 r44, java.lang.String r45, java.lang.String r46) {
        /*
            Method dump skipped, instruction units count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nma.m(la3, wh9, java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(int i, la3 la3Var, String str) {
        ima imaVar;
        tui tuiVar;
        Integer num;
        int iIntValue;
        Object objA;
        int i2;
        Integer num2;
        if (la3Var instanceof ima) {
            imaVar = (ima) la3Var;
            int i3 = imaVar.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                imaVar.A = i3 - Integer.MIN_VALUE;
            } else {
                imaVar = new ima(this, la3Var);
            }
        } else {
            imaVar = new ima(this, la3Var);
        }
        Object objM0 = imaVar.y;
        int i4 = imaVar.A;
        int i5 = 2;
        ja3 ja3Var = null;
        Comparable comparable = jc3.q;
        if (i4 != 0) {
            if (i4 == 1) {
                i = imaVar.w;
                str = imaVar.v;
                d26.N(objM0);
                tuiVar = (tui) objM0;
                if (tuiVar != null) {
                    num = new Integer(tuiVar.c);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                        imaVar.v = null;
                        imaVar.w = i;
                        imaVar.x = iIntValue;
                        imaVar.A = 2;
                        objA = this.d.a(str, imaVar);
                        if (objA != comparable) {
                            objM0 = objA;
                            i2 = iIntValue;
                        }
                    }
                }
                return null;
            }
            if (i4 != 2) {
                if (i4 == 3) {
                    i = imaVar.w;
                    str = imaVar.v;
                    d26.N(objM0);
                    num2 = (Integer) objM0;
                    if (num2 != null || num2.intValue() >= i) {
                        return num2;
                    }
                    imaVar.v = str;
                    imaVar.w = i;
                    imaVar.A = 4;
                    if (this.j.b(imaVar) != comparable) {
                    }
                } else {
                    if (i4 != 4) {
                        if (i4 == 5) {
                            d26.N(objM0);
                            return objM0;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = imaVar.w;
                    str = imaVar.v;
                    d26.N(objM0);
                }
                imaVar.v = null;
                imaVar.w = i;
                imaVar.A = 5;
                Comparable comparableS = s(str, imaVar);
                if (comparableS != comparable) {
                    return comparableS;
                }
            } else {
                i2 = imaVar.x;
                d26.N(objM0);
            }
            return new Integer(i2 - ((Number) objM0).intValue());
        }
        d26.N(objM0);
        int iOrdinal = this.a.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 3) {
                imaVar.v = str;
                imaVar.w = i;
                imaVar.A = 3;
                objM0 = s(str, imaVar);
                if (objM0 != comparable) {
                    num2 = (Integer) objM0;
                    if (num2 != null) {
                    }
                    return num2;
                }
            }
            return null;
        }
        imaVar.v = str;
        imaVar.w = i;
        imaVar.A = 1;
        objM0 = leg.M0(imaVar, new tse(i5, ja3Var, (byte) 22), this.g.a, true, false);
        if (objM0 != comparable) {
            tuiVar = (tui) objM0;
            if (tuiVar != null) {
                num = new Integer(tuiVar.c);
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                    imaVar.v = null;
                    imaVar.w = i;
                    imaVar.x = iIntValue;
                    imaVar.A = 2;
                    objA = this.d.a(str, imaVar);
                    if (objA != comparable) {
                        objM0 = objA;
                        i2 = iIntValue;
                        return new Integer(i2 - ((Number) objM0).intValue());
                    }
                }
            }
            return null;
        }
        return comparable;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(la3 la3Var, wh9 wh9Var, String str) {
        jma jmaVar;
        if (la3Var instanceof jma) {
            jmaVar = (jma) la3Var;
            int i = jmaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jmaVar.x = i - Integer.MIN_VALUE;
            } else {
                jmaVar = new jma(this, la3Var);
            }
        } else {
            jmaVar = new jma(this, la3Var);
        }
        Object objK = jmaVar.v;
        int i2 = jmaVar.x;
        if (i2 == 0) {
            d26.N(objK);
            int iOrdinal = wh9Var.ordinal();
            if (iOrdinal == 0) {
                return "movies";
            }
            if (iOrdinal != 1) {
                return null;
            }
            jmaVar.x = 1;
            objK = this.f.k(str, jmaVar);
            jc3 jc3Var = jc3.q;
            if (objK == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objK);
        }
        cze czeVar = (cze) objK;
        return (czeVar == null || !czeVar.H()) ? "tv" : "anime";
    }

    /* JADX WARN: Failed to calculate best type for var: r28v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r28v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r28v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r28v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v1 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final java.lang.Object q(defpackage.la3 r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, boolean r52, boolean r53) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nma.q(la3, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(ut5 ut5Var, la3 la3Var) {
        lma lmaVar;
        ut5 ut5Var2;
        vnj vnjVar;
        Object objP;
        if (la3Var instanceof lma) {
            lmaVar = (lma) la3Var;
            int i = lmaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                lmaVar.y = i - Integer.MIN_VALUE;
            } else {
                lmaVar = new lma(this, la3Var);
            }
        } else {
            lmaVar = new lma(this, la3Var);
        }
        Object objV = lmaVar.w;
        int i2 = lmaVar.y;
        mbj mbjVar = this.i;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            if (this.a == wv0.x) {
                abj abjVar = mbjVar.x;
                lmaVar.v = ut5Var;
                lmaVar.y = 1;
                objV = bf3.v(abjVar, lmaVar);
                if (objV != jc3Var) {
                }
                return jc3Var;
            }
            return null;
        }
        if (i2 == 1) {
            ut5Var = lmaVar.v;
            d26.N(objV);
        } else {
            if (i2 == 2) {
                ut5Var = lmaVar.v;
                d26.N(objV);
                if (objV != null) {
                    lmaVar.v = ut5Var;
                    lmaVar.y = 3;
                    if (this.j.b(lmaVar) != jc3Var) {
                        ut5Var2 = ut5Var;
                        abj abjVar2 = mbjVar.x;
                        lmaVar.v = ut5Var2;
                        lmaVar.y = 4;
                        objV = bf3.v(abjVar2, lmaVar);
                        if (objV != jc3Var) {
                        }
                    }
                    return jc3Var;
                }
                return null;
            }
            if (i2 == 3) {
                ut5Var2 = lmaVar.v;
                d26.N(objV);
                abj abjVar3 = mbjVar.x;
                lmaVar.v = ut5Var2;
                lmaVar.y = 4;
                objV = bf3.v(abjVar3, lmaVar);
                if (objV != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    d26.N(objV);
                    return objV;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ut5Var2 = lmaVar.v;
            d26.N(objV);
        }
        vnjVar = (vnj) objV;
        if (vnjVar != null) {
            lmaVar.v = null;
            lmaVar.y = 5;
            objP = ut5Var2.p(vnjVar, lmaVar);
            if (objP != jc3Var) {
                return jc3Var;
            }
            return objP;
        }
        return null;
        vnj vnjVar2 = (vnj) objV;
        if (vnjVar2 != null) {
            lmaVar.v = ut5Var;
            lmaVar.y = 2;
            objV = ut5Var.p(vnjVar2, lmaVar);
            if (objV != jc3Var) {
                if (objV != null) {
                    lmaVar.v = ut5Var;
                    lmaVar.y = 3;
                    if (this.j.b(lmaVar) != jc3Var) {
                        ut5Var2 = ut5Var;
                        abj abjVar4 = mbjVar.x;
                        lmaVar.v = ut5Var2;
                        lmaVar.y = 4;
                        objV = bf3.v(abjVar4, lmaVar);
                        if (objV != jc3Var) {
                            vnjVar = (vnj) objV;
                            if (vnjVar != null) {
                                lmaVar.v = null;
                                lmaVar.y = 5;
                                objP = ut5Var2.p(vnjVar, lmaVar);
                                if (objP != jc3Var) {
                                    return objP;
                                }
                            }
                        }
                    }
                }
            }
            return jc3Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public final Comparable s(String str, la3 la3Var) {
        mma mmaVar;
        vnj vnjVar;
        Integer[] numArr;
        Integer[] numArr2;
        ?? r10;
        Integer num;
        int i;
        Integer[] numArr3;
        boolean z;
        Integer numB;
        Integer[] numArr4;
        int iIntValue;
        if (la3Var instanceof mma) {
            mmaVar = (mma) la3Var;
            int i2 = mmaVar.D;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mmaVar.D = i2 - Integer.MIN_VALUE;
            } else {
                mmaVar = new mma(this, la3Var);
            }
        } else {
            mmaVar = new mma(this, la3Var);
        }
        Object objV = mmaVar.B;
        int i3 = mmaVar.D;
        ob8 ob8Var = this.d;
        ?? r6 = 1;
        boolean z2 = true;
        Integer num2 = null;
        boolean z3 = false;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objV);
            abj abjVar = this.i.x;
            mmaVar.v = str;
            mmaVar.D = 1;
            objV = bf3.v(abjVar, mmaVar);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            str = mmaVar.v;
            d26.N(objV);
        } else {
            if (i3 == 2) {
                boolean z4 = mmaVar.A;
                i = mmaVar.z;
                numArr = mmaVar.y;
                numArr3 = mmaVar.x;
                vnjVar = mmaVar.w;
                d26.N(objV);
                z = z4;
                num = new Integer(i - ((Number) objV).intValue());
                numArr2 = numArr3;
                r10 = z;
                numArr[r10] = num;
                numB = vnjVar.b();
                if (numB != null) {
                    iIntValue = numB.intValue();
                    mmaVar.v = null;
                    mmaVar.w = null;
                    mmaVar.x = numArr2;
                    mmaVar.y = numArr2;
                    mmaVar.z = iIntValue;
                    mmaVar.A = true;
                    mmaVar.D = 3;
                    objV = leg.M0(mmaVar, new va8(z3 ? 1 : 0, (byte) 5), ob8Var.a, true, false);
                    if (objV != jc3Var) {
                        numArr4 = numArr2;
                    }
                    return jc3Var;
                }
                numArr4 = numArr2;
                numArr2[r6] = num2;
                numArr4.getClass();
                return ql2.Z0(ze0.M0(numArr4));
            }
            if (i3 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z5 = mmaVar.A;
            iIntValue = mmaVar.z;
            numArr2 = mmaVar.y;
            numArr4 = mmaVar.x;
            d26.N(objV);
            z2 = z5;
        }
        num2 = new Integer(iIntValue - ((Number) objV).intValue());
        r6 = z2;
        numArr2[r6] = num2;
        numArr4.getClass();
        return ql2.Z0(ze0.M0(numArr4));
        vnjVar = (vnj) objV;
        if (vnjVar == null) {
            return null;
        }
        numArr = new Integer[2];
        Integer numA = vnjVar.a();
        if (numA == null) {
            numArr2 = numArr;
            r10 = 0;
            num = null;
            numArr[r10] = num;
            numB = vnjVar.b();
            if (numB != null) {
                iIntValue = numB.intValue();
                mmaVar.v = null;
                mmaVar.w = null;
                mmaVar.x = numArr2;
                mmaVar.y = numArr2;
                mmaVar.z = iIntValue;
                mmaVar.A = true;
                mmaVar.D = 3;
                objV = leg.M0(mmaVar, new va8(z3 ? 1 : 0, (byte) 5), ob8Var.a, true, false);
                if (objV != jc3Var) {
                    numArr4 = numArr2;
                    num2 = new Integer(iIntValue - ((Number) objV).intValue());
                    r6 = z2;
                }
            } else {
                numArr4 = numArr2;
            }
            numArr2[r6] = num2;
            numArr4.getClass();
            return ql2.Z0(ze0.M0(numArr4));
        }
        int iIntValue2 = numA.intValue();
        mmaVar.v = null;
        mmaVar.w = vnjVar;
        mmaVar.x = numArr;
        mmaVar.y = numArr;
        mmaVar.z = iIntValue2;
        mmaVar.A = false;
        mmaVar.D = 2;
        objV = ob8Var.a(str, mmaVar);
        if (objV != jc3Var) {
            i = iIntValue2;
            numArr3 = numArr;
            z = false;
            num = new Integer(i - ((Number) objV).intValue());
            numArr2 = numArr3;
            r10 = z;
            numArr[r10] = num;
            numB = vnjVar.b();
            if (numB != null) {
                iIntValue = numB.intValue();
                mmaVar.v = null;
                mmaVar.w = null;
                mmaVar.x = numArr2;
                mmaVar.y = numArr2;
                mmaVar.z = iIntValue;
                mmaVar.A = true;
                mmaVar.D = 3;
                objV = leg.M0(mmaVar, new va8(z3 ? 1 : 0, (byte) 5), ob8Var.a, true, false);
                if (objV != jc3Var) {
                    numArr4 = numArr2;
                    num2 = new Integer(iIntValue - ((Number) objV).intValue());
                    r6 = z2;
                }
            } else {
                numArr4 = numArr2;
            }
            numArr2[r6] = num2;
            numArr4.getClass();
            return ql2.Z0(ze0.M0(numArr4));
        }
        return jc3Var;
    }
}
