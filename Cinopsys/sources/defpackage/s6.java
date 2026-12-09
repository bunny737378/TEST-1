package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'w' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class s6 {
    public static final s6 A;
    public static final s6 B;
    public static final s6 C;
    public static final s6 D;
    public static final s6 E;
    public static final s6 F;
    public static final s6 G;
    public static final s6 H;
    public static final s6 I;
    public static final s6 J;
    public static final s6 K;
    public static final s6 L;
    public static final s6 M;
    public static final s6 N;
    public static final /* synthetic */ s6[] O;
    public static final /* synthetic */ ws4 P;
    public static final s6 w;
    public static final s6 x;
    public static final s6 y;
    public static final s6 z;
    public final List q;
    public final u8 t;
    public final byte u;
    public final boolean v;

    static {
        List listO = bn1.O(1, 5, 15, 30, 80, 150, 350, 750);
        u8 u8Var = u8.q;
        s6 s6Var = new s6("FINAL_CREDITS", 0, listO, u8Var, 1, false);
        w = s6Var;
        List listO2 = bn1.O(50, 150, 400, 1000);
        u8 u8Var2 = u8.t;
        s6 s6Var2 = new s6("LONG_HAUL", 1, listO2, u8Var2, 2, false);
        x = s6Var2;
        s6 s6Var3 = new s6("SEASON_FINALE", 2, bn1.O(3, 10, 40, 150, 400, 700, 1400, 2500), u8Var, 3, false);
        y = s6Var3;
        s6 s6Var4 = new s6("PILOT_EPISODE", 3, bn1.O(3, 10, 30, 100, 200, 350, 600, 1200), u8Var, 4, false);
        z = s6Var4;
        s6 s6Var5 = new s6("DECADES", 4, bn1.O(3, 5, 8, 11), u8Var, 5, false);
        A = s6Var5;
        List listO3 = bn1.O(4, 8, 12, 16);
        u8 u8Var3 = u8.v;
        s6 s6Var6 = new s6("GENRES", 5, listO3, u8Var3, 6, false);
        B = s6Var6;
        s6 s6Var7 = new s6("ATLAS", 6, bn1.O(5, 10, 20, 30, 40, 50, 60, 75), u8Var3, 7, false);
        C = s6Var7;
        s6 s6Var8 = new s6("DIRECTORS", 7, bn1.O(1, 3, 10, 20, 40, 80, 200, 400), u8Var3, 8, false);
        D = s6Var8;
        s6 s6Var9 = new s6("FAMILIAR_FACE", 8, bn1.O(1, 3, 10, 20, 40, 80, 200, 400), u8Var3, 9, false);
        E = s6Var9;
        s6 s6Var10 = new s6("MONTHS", 9, bn1.O(3, 6, 12, 24, 36, 60, 120, 180), u8Var2, 10, false);
        F = s6Var10;
        s6 s6Var11 = new s6("DOUBLE_FEATURE", 10, bn1.O(1, 3, 8, 20, 50, 100, 250, 500), u8Var2, 11, false);
        G = s6Var11;
        s6 s6Var12 = new s6("DAY_ONE", 11, bn1.O(1, 10, 50, 250), u8Var2, 12, false);
        H = s6Var12;
        s6 s6Var13 = new s6("TIME_WARP", 12, bn1.N(1), u8Var2, 13, true);
        I = s6Var13;
        s6 s6Var14 = new s6("FULL_CIRCLE", 13, bn1.N(1), u8Var2, 14, true);
        J = s6Var14;
        s6 s6Var15 = new s6("TICKET_STUBS", 14, bn1.O(10, 25, 60, 125, 350, 750, 1500, 3000), u8Var, 15, false);
        K = s6Var15;
        s6 s6Var16 = new s6("REMOTE_CONTROL", 15, bn1.O(20, 100, 500, 2500, 6000, 12000, 20000, 40000), u8Var, 16, false);
        L = s6Var16;
        s6 s6Var17 = new s6("RUNNING_TIME", 16, bn1.O(1440, 10080, 43200, 144000, 262080, 525600, 1051200, 1576800), u8Var, 17, false);
        M = s6Var17;
        s6 s6Var18 = new s6("RATINGS", 17, bn1.O(5, 20, 60, 150, 400, 1000, 2000, 5000), u8.u, 18, false);
        N = s6Var18;
        s6[] s6VarArr = {s6Var, s6Var2, s6Var3, s6Var4, s6Var5, s6Var6, s6Var7, s6Var8, s6Var9, s6Var10, s6Var11, s6Var12, s6Var13, s6Var14, s6Var15, s6Var16, s6Var17, s6Var18};
        O = s6VarArr;
        P = new ws4(s6VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s6(String str, int i, List list, u8 u8Var, int i2, boolean z2) {
        super(str, i);
        this.q = list;
        this.t = u8Var;
        this.u = i2;
        this.v = z2;
    }

    public static s6 valueOf(String str) {
        return (s6) Enum.valueOf(s6.class, str);
    }

    public static s6[] values() {
        return (s6[]) O.clone();
    }
}
