package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class tpe {
    public static final tpe q;
    public static final tpe t;
    public static final /* synthetic */ tpe[] u;

    static {
        tpe tpeVar = new tpe("GENERAL", 0);
        q = tpeVar;
        tpe tpeVar2 = new tpe("FALLBACK", 1);
        t = tpeVar2;
        u = new tpe[]{tpeVar, tpeVar2};
    }

    public static tpe valueOf(String str) {
        return (tpe) Enum.valueOf(tpe.class, str);
    }

    public static tpe[] values() {
        return (tpe[]) u.clone();
    }
}
