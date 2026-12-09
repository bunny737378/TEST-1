package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class l4a {
    public static final l4a q;
    public static final /* synthetic */ l4a[] t;

    static {
        l4a l4aVar = new l4a("Default", 0);
        q = l4aVar;
        t = new l4a[]{l4aVar, new l4a("UserInput", 1), new l4a("PreventUserInput", 2)};
    }

    public static l4a valueOf(String str) {
        return (l4a) Enum.valueOf(l4a.class, str);
    }

    public static l4a[] values() {
        return (l4a[]) t.clone();
    }
}
