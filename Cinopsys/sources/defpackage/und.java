package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class und {
    public static final und q;
    public static final und t;
    public static final und u;
    public static final und v;
    public static final und w;
    public static final /* synthetic */ und[] x;

    static {
        und undVar = new und("TopBar", 0);
        q = undVar;
        und undVar2 = new und("MainContent", 1);
        t = undVar2;
        und undVar3 = new und("Snackbar", 2);
        u = undVar3;
        und undVar4 = new und("Fab", 3);
        v = undVar4;
        und undVar5 = new und("BottomBar", 4);
        w = undVar5;
        x = new und[]{undVar, undVar2, undVar3, undVar4, undVar5};
    }

    public static und valueOf(String str) {
        return (und) Enum.valueOf(und.class, str);
    }

    public static und[] values() {
        return (und[]) x.clone();
    }
}
