package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k4a {
    public static final k4a q;
    public static final k4a t;
    public static final k4a u;
    public static final /* synthetic */ k4a[] v;

    static {
        k4a k4aVar = new k4a("Default", 0);
        q = k4aVar;
        k4a k4aVar2 = new k4a("UserInput", 1);
        t = k4aVar2;
        k4a k4aVar3 = new k4a("PreventUserInput", 2);
        u = k4aVar3;
        v = new k4a[]{k4aVar, k4aVar2, k4aVar3};
    }

    public static k4a valueOf(String str) {
        return (k4a) Enum.valueOf(k4a.class, str);
    }

    public static k4a[] values() {
        return (k4a[]) v.clone();
    }
}
