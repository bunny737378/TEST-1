package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class rfi {
    public static final rfi q;
    public static final rfi t;
    public static final /* synthetic */ rfi[] u;

    static {
        rfi rfiVar = new rfi("DEFERRED", 0);
        q = rfiVar;
        rfi rfiVar2 = new rfi("IMMEDIATE", 1);
        t = rfiVar2;
        u = new rfi[]{rfiVar, rfiVar2, new rfi("EXCLUSIVE", 2)};
    }

    public static rfi valueOf(String str) {
        return (rfi) Enum.valueOf(rfi.class, str);
    }

    public static rfi[] values() {
        return (rfi[]) u.clone();
    }
}
