package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class w6e {
    public static final w6e q;
    public static final /* synthetic */ w6e[] t;

    static {
        w6e w6eVar = new w6e("EditableText", 0);
        q = w6eVar;
        t = new w6e[]{w6eVar, new w6e("StaticText", 1)};
    }

    public static w6e valueOf(String str) {
        return (w6e) Enum.valueOf(w6e.class, str);
    }

    public static w6e[] values() {
        return (w6e[]) t.clone();
    }
}
