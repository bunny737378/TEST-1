package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class l2d {
    public static final l2d q;
    public static final l2d t;
    public static final /* synthetic */ l2d[] u;

    static {
        l2d l2dVar = new l2d("FOLLOWING", 0);
        q = l2dVar;
        l2d l2dVar2 = new l2d("FOLLOWER", 1);
        t = l2dVar2;
        u = new l2d[]{l2dVar, l2dVar2};
    }

    public static l2d valueOf(String str) {
        return (l2d) Enum.valueOf(l2d.class, str);
    }

    public static l2d[] values() {
        return (l2d[]) u.clone();
    }
}
