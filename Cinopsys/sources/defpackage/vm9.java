package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vm9 {
    public static final vm9 A;
    public static final /* synthetic */ vm9[] B;
    public static final /* synthetic */ ws4 C;
    public static final vm9 q;
    public static final vm9 t;
    public static final vm9 u;
    public static final vm9 v;
    public static final vm9 w;
    public static final vm9 x;
    public static final vm9 y;
    public static final vm9 z;

    static {
        vm9 vm9Var = new vm9("MARKS_WATCHED", 0);
        q = vm9Var;
        vm9 vm9Var2 = new vm9("NOTE_LIMIT", 1);
        t = vm9Var2;
        vm9 vm9Var3 = new vm9("ERASES_HISTORY", 2);
        u = vm9Var3;
        vm9 vm9Var4 = new vm9("ERASES_RATING", 3);
        v = vm9Var4;
        vm9 vm9Var5 = new vm9("REPLACES_STATUS", 4);
        w = vm9Var5;
        vm9 vm9Var6 = new vm9("NOT_IN_LIBRARY", 5);
        x = vm9Var6;
        vm9 vm9Var7 = new vm9("NOT_WATCHED_THERE", 6);
        y = vm9Var7;
        vm9 vm9Var8 = new vm9("PLAY_UNNAMED", 7);
        z = vm9Var8;
        vm9 vm9Var9 = new vm9("PLAY_KEPT", 8);
        A = vm9Var9;
        vm9[] vm9VarArr = {vm9Var, vm9Var2, vm9Var3, vm9Var4, vm9Var5, vm9Var6, vm9Var7, vm9Var8, vm9Var9};
        B = vm9VarArr;
        C = new ws4(vm9VarArr);
    }

    public static vm9 valueOf(String str) {
        return (vm9) Enum.valueOf(vm9.class, str);
    }

    public static vm9[] values() {
        return (vm9[]) B.clone();
    }
}
