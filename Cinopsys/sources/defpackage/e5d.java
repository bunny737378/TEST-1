package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class e5d {
    public static final e5d q;
    public static final e5d t;
    public static final e5d u;
    public static final /* synthetic */ e5d[] v;

    static {
        e5d e5dVar = new e5d("NONE", 0);
        q = e5dVar;
        e5d e5dVar2 = new e5d("RATING_CLEARED", 1);
        t = e5dVar2;
        e5d e5dVar3 = new e5d("OFFER_REMOVE_RATING", 2);
        u = e5dVar3;
        v = new e5d[]{e5dVar, e5dVar2, e5dVar3};
    }

    public static e5d valueOf(String str) {
        return (e5d) Enum.valueOf(e5d.class, str);
    }

    public static e5d[] values() {
        return (e5d[]) v.clone();
    }
}
