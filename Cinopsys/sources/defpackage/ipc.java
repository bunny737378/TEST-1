package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ipc {
    public static final ipc q;
    public static final ipc t;
    public static final ipc u;
    public static final ipc v;
    public static final ipc w;
    public static final /* synthetic */ ipc[] x;

    static {
        ipc ipcVar = new ipc("LOADING", 0);
        q = ipcVar;
        ipc ipcVar2 = new ipc("WATCHING", 1);
        t = ipcVar2;
        ipc ipcVar3 = new ipc("WATCHED", 2);
        u = ipcVar3;
        ipc ipcVar4 = new ipc("IN_WATCHLIST", 3);
        v = ipcVar4;
        ipc ipcVar5 = new ipc("DEFAULT", 4);
        w = ipcVar5;
        x = new ipc[]{ipcVar, ipcVar2, ipcVar3, ipcVar4, ipcVar5};
    }

    public static ipc valueOf(String str) {
        return (ipc) Enum.valueOf(ipc.class, str);
    }

    public static ipc[] values() {
        return (ipc[]) x.clone();
    }
}
