package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class b3c {
    public static final b3c q;
    public static final b3c t;
    public static final b3c u;
    public static final b3c v;
    public static final /* synthetic */ b3c[] w;

    static {
        b3c b3cVar = new b3c("WATCHED", 0);
        q = b3cVar;
        b3c b3cVar2 = new b3c("NEXT", 1);
        t = b3cVar2;
        b3c b3cVar3 = new b3c("UNWATCHED", 2);
        u = b3cVar3;
        b3c b3cVar4 = new b3c("UNAIRED", 3);
        v = b3cVar4;
        w = new b3c[]{b3cVar, b3cVar2, b3cVar3, b3cVar4};
    }

    public static b3c valueOf(String str) {
        return (b3c) Enum.valueOf(b3c.class, str);
    }

    public static b3c[] values() {
        return (b3c[]) w.clone();
    }
}
