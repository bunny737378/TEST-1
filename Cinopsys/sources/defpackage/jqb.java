package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class jqb {
    public static final jqb A;
    public static final jqb B;
    public static final jqb C;
    public static final jqb D;
    public static final jqb E;
    public static final /* synthetic */ jqb[] F;
    public static final jqb q;
    public static final jqb t;
    public static final jqb u;
    public static final jqb v;
    public static final jqb w;
    public static final jqb x;
    public static final jqb y;
    public static final jqb z;

    static {
        jqb jqbVar = new jqb("ANY", 0);
        q = jqbVar;
        jqb jqbVar2 = new jqb("RUNTIME_UNDER_90_MIN", 1);
        t = jqbVar2;
        jqb jqbVar3 = new jqb("RUNTIME_90_120_MIN", 2);
        u = jqbVar3;
        jqb jqbVar4 = new jqb("RUNTIME_2_3_HRS", 3);
        v = jqbVar4;
        jqb jqbVar5 = new jqb("RUNTIME_3_PLUS_HRS", 4);
        w = jqbVar5;
        jqb jqbVar6 = new jqb("RATING_5_PLUS", 5);
        x = jqbVar6;
        jqb jqbVar7 = new jqb("RATING_6_PLUS", 6);
        y = jqbVar7;
        jqb jqbVar8 = new jqb("RATING_7_PLUS", 7);
        z = jqbVar8;
        jqb jqbVar9 = new jqb("RATING_8_PLUS", 8);
        A = jqbVar9;
        jqb jqbVar10 = new jqb("RATING_9_PLUS", 9);
        B = jqbVar10;
        jqb jqbVar11 = new jqb("YEAR_PLUS", 10);
        C = jqbVar11;
        jqb jqbVar12 = new jqb("YEAR_DECADE", 11);
        D = jqbVar12;
        jqb jqbVar13 = new jqb("OLDER", 12);
        E = jqbVar13;
        F = new jqb[]{jqbVar, jqbVar2, jqbVar3, jqbVar4, jqbVar5, jqbVar6, jqbVar7, jqbVar8, jqbVar9, jqbVar10, jqbVar11, jqbVar12, jqbVar13};
    }

    public static jqb valueOf(String str) {
        return (jqb) Enum.valueOf(jqb.class, str);
    }

    public static jqb[] values() {
        return (jqb[]) F.clone();
    }
}
