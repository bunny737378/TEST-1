package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class vnd {
    public static final vnd q;
    public static final vnd t;
    public static final /* synthetic */ vnd[] u;

    static {
        vnd vndVar = new vnd("FILL", 0);
        q = vndVar;
        vnd vndVar2 = new vnd("FIT", 1);
        t = vndVar2;
        u = new vnd[]{vndVar, vndVar2};
    }

    public static vnd valueOf(String str) {
        return (vnd) Enum.valueOf(vnd.class, str);
    }

    public static vnd[] values() {
        return (vnd[]) u.clone();
    }
}
