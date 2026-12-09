package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class in2 {
    public static final float[] a;
    public static final float[] b;
    public static final wfi c;
    public static final wfi d;
    public static final ned e;
    public static final ned f;
    public static final ned g;
    public static final ned h;
    public static final ned i;
    public static final ned j;
    public static final ned k;
    public static final ned l;
    public static final ned m;
    public static final ned n;
    public static final ned o;
    public static final ned p;
    public static final ned q;
    public static final ned r;
    public static final pf7 s;
    public static final pf7 t;
    public static final ned u;
    public static final ned v;
    public static final ned w;
    public static final tna x;
    public static final en2[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        wfi wfiVar = new wfi(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        wfi wfiVar2 = new wfi(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        wfi wfiVar3 = new wfi(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = wfiVar3;
        wfi wfiVar4 = new wfi(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = wfiVar4;
        d7k d7kVar = dtk.z;
        ned nedVar = new ned("sRGB IEC61966-2.1", fArr, d7kVar, wfiVar, 0);
        e = nedVar;
        ned nedVar2 = new ned("sRGB IEC61966-2.1 (Linear)", fArr, d7kVar, 1.0d, 0.0f, 1.0f, 1);
        f = nedVar2;
        ned nedVar3 = new ned("scRGB-nl IEC 61966-2-2:2003", fArr, d7kVar, null, new fn2((byte) 17), new fn2((byte) 18), -0.799f, 2.399f, wfiVar, 2);
        g = nedVar3;
        ned nedVar4 = new ned("scRGB IEC 61966-2-2:2003", fArr, d7kVar, 1.0d, -0.5f, 7.499f, 3);
        h = nedVar4;
        ned nedVar5 = new ned("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, d7kVar, new wfi(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        i = nedVar5;
        ned nedVar6 = new ned("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, d7kVar, new wfi(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        j = nedVar6;
        ned nedVar7 = new ned("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new d7k(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        k = nedVar7;
        ned nedVar8 = new ned("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, d7kVar, wfiVar, 7);
        l = nedVar8;
        ned nedVar9 = new ned("NTSC (1953)", fArr2, dtk.w, new wfi(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        m = nedVar9;
        ned nedVar10 = new ned("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, d7kVar, new wfi(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        n = nedVar10;
        ned nedVar11 = new ned("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, d7kVar, 2.2d, 0.0f, 1.0f, 10);
        o = nedVar11;
        ned nedVar12 = new ned("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, dtk.x, new wfi(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        p = nedVar12;
        d7k d7kVar2 = dtk.y;
        ned nedVar13 = new ned("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, d7kVar2, 1.0d, -65504.0f, 65504.0f, 12);
        q = nedVar13;
        ned nedVar14 = new ned("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, d7kVar2, 1.0d, -65504.0f, 65504.0f, 13);
        r = nedVar14;
        pf7 pf7Var = new pf7("Generic XYZ", 12884901889L, 14, (byte) 1);
        s = pf7Var;
        pf7 pf7Var2 = new pf7("Generic L*a*b*", 12884901890L, 15, (byte) 0);
        t = pf7Var2;
        ned nedVar15 = new ned("None", fArr, d7kVar, wfiVar2, 16);
        u = nedVar15;
        ned nedVar16 = new ned("Hybrid Log Gamma encoding", fArr3, d7kVar, null, new fn2((byte) 19), new fn2((byte) 20), 0.0f, 1.0f, wfiVar3, 17);
        v = nedVar16;
        ned nedVar17 = new ned("Perceptual Quantizer encoding", fArr3, d7kVar, null, new fn2((byte) 21), new fn2((byte) 22), 0.0f, 1.0f, wfiVar4, 18);
        w = nedVar17;
        tna tnaVar = new tna(19, 12884901890L, "Oklab");
        x = tnaVar;
        y = new en2[]{nedVar, nedVar2, nedVar3, nedVar4, nedVar5, nedVar6, nedVar7, nedVar8, nedVar9, nedVar10, nedVar11, nedVar12, nedVar13, nedVar14, pf7Var, pf7Var2, nedVar15, nedVar16, nedVar17, tnaVar};
    }

    public static double a(wfi wfiVar, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = wfiVar.b;
        double d6 = wfiVar.c;
        double d7 = wfiVar.d;
        double d8 = wfiVar.e;
        double d9 = wfiVar.f;
        double d10 = d5 * d4;
        return (wfiVar.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(wfi wfiVar, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / wfiVar.b;
        double d5 = 1.0d / wfiVar.c;
        double d6 = 1.0d / wfiVar.d;
        double d7 = wfiVar.e;
        double d8 = wfiVar.f;
        double d9 = (d2 * d3) / (wfiVar.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(wfi wfiVar, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = wfiVar.b;
        double d6 = wfiVar.d;
        double dPow = (Math.pow(d4, d6) * wfiVar.c) + d5;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d4, d6) * wfiVar.f) + wfiVar.e), wfiVar.g) * d3;
    }

    public static double d(wfi wfiVar, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -wfiVar.b;
        double d6 = wfiVar.e;
        double d7 = 1.0d / wfiVar.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-wfiVar.f)) + wfiVar.c), 1.0d / wfiVar.d) * d3;
    }
}
