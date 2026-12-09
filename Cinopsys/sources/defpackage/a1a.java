package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class a1a {
    public static final a1a q;
    public static final a1a t;
    public static final a1a u;
    public static final a1a v;
    public static final /* synthetic */ a1a[] w;
    public static final /* synthetic */ ws4 x;

    static {
        a1a a1aVar = new a1a("WATCHLIST", 0);
        q = a1aVar;
        a1a a1aVar2 = new a1a("WATCHED", 1);
        t = a1aVar2;
        a1a a1aVar3 = new a1a("CALENDAR", 2);
        u = a1aVar3;
        a1a a1aVar4 = new a1a("DROPPED", 3);
        v = a1aVar4;
        a1a[] a1aVarArr = {a1aVar, a1aVar2, a1aVar3, a1aVar4};
        w = a1aVarArr;
        x = new ws4(a1aVarArr);
    }

    public static ws4 a() {
        return x;
    }

    public static a1a valueOf(String str) {
        return (a1a) Enum.valueOf(a1a.class, str);
    }

    public static a1a[] values() {
        return (a1a[]) w.clone();
    }
}
