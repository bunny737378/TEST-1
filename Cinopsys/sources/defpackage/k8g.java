package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class k8g {
    public static final k8g q;
    public static final k8g t;
    public static final /* synthetic */ k8g[] u;

    static {
        k8g k8gVar = new k8g("MOVIES", 0);
        q = k8gVar;
        k8g k8gVar2 = new k8g("SHOWS", 1);
        t = k8gVar2;
        u = new k8g[]{k8gVar, k8gVar2};
    }

    public static k8g valueOf(String str) {
        return (k8g) Enum.valueOf(k8g.class, str);
    }

    public static k8g[] values() {
        return (k8g[]) u.clone();
    }
}
