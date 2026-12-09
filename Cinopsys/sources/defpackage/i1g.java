package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class i1g {
    public static final i1g q;
    public static final i1g t;
    public static final /* synthetic */ i1g[] u;
    public static final /* synthetic */ ws4 v;

    static {
        i1g i1gVar = new i1g("ASCENDING", 0);
        q = i1gVar;
        i1g i1gVar2 = new i1g("DESCENDING", 1);
        t = i1gVar2;
        i1g[] i1gVarArr = {i1gVar, i1gVar2};
        u = i1gVarArr;
        v = new ws4(i1gVarArr);
    }

    public static i1g valueOf(String str) {
        return (i1g) Enum.valueOf(i1g.class, str);
    }

    public static i1g[] values() {
        return (i1g[]) u.clone();
    }
}
