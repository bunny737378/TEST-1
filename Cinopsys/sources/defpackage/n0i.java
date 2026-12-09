package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class n0i {
    public static final n0i q;
    public static final n0i t;
    public static final /* synthetic */ n0i[] u;

    static {
        n0i n0iVar = new n0i("TRENDING", 0);
        q = n0iVar;
        n0i n0iVar2 = new n0i("POPULAR", 1);
        t = n0iVar2;
        u = new n0i[]{n0iVar, n0iVar2};
    }

    public static n0i valueOf(String str) {
        return (n0i) Enum.valueOf(n0i.class, str);
    }

    public static n0i[] values() {
        return (n0i[]) u.clone();
    }
}
