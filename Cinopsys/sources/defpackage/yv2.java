package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class yv2 {
    public static final yv2 q;
    public static final /* synthetic */ yv2[] t;

    /* JADX INFO: Fake field, exist only in values array */
    yv2 EF0;

    static {
        yv2 yv2Var = new yv2("NOT_SET", 0);
        yv2 yv2Var2 = new yv2("EVENT_OVERRIDE", 1);
        q = yv2Var2;
        t = new yv2[]{yv2Var, yv2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, yv2Var);
        sparseArray.put(5, yv2Var2);
    }

    public static yv2 valueOf(String str) {
        return (yv2) Enum.valueOf(yv2.class, str);
    }

    public static yv2[] values() {
        return (yv2[]) t.clone();
    }
}
