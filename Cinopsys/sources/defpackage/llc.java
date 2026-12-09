package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class llc {
    public static final llc q;
    public static final /* synthetic */ llc[] t;

    static {
        llc llcVar = new llc("DEFAULT", 0);
        q = llcVar;
        llc llcVar2 = new llc("UNMETERED_ONLY", 1);
        llc llcVar3 = new llc("UNMETERED_OR_DAILY", 2);
        llc llcVar4 = new llc("FAST_IF_RADIO_AWAKE", 3);
        llc llcVar5 = new llc("NEVER", 4);
        llc llcVar6 = new llc("UNRECOGNIZED", 5);
        t = new llc[]{llcVar, llcVar2, llcVar3, llcVar4, llcVar5, llcVar6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, llcVar);
        sparseArray.put(1, llcVar2);
        sparseArray.put(2, llcVar3);
        sparseArray.put(3, llcVar4);
        sparseArray.put(4, llcVar5);
        sparseArray.put(-1, llcVar6);
    }

    public static llc valueOf(String str) {
        return (llc) Enum.valueOf(llc.class, str);
    }

    public static llc[] values() {
        return (llc[]) t.clone();
    }
}
