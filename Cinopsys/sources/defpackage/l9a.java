package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class l9a {
    public static final SparseArray q;
    public static final /* synthetic */ l9a[] t;

    /* JADX INFO: Fake field, exist only in values array */
    l9a EF1;

    static {
        l9a l9aVar = new l9a("MOBILE", 0);
        l9a l9aVar2 = new l9a("WIFI", 1);
        l9a l9aVar3 = new l9a("MOBILE_MMS", 2);
        l9a l9aVar4 = new l9a("MOBILE_SUPL", 3);
        l9a l9aVar5 = new l9a("MOBILE_DUN", 4);
        l9a l9aVar6 = new l9a("MOBILE_HIPRI", 5);
        l9a l9aVar7 = new l9a("WIMAX", 6);
        l9a l9aVar8 = new l9a("BLUETOOTH", 7);
        l9a l9aVar9 = new l9a("DUMMY", 8);
        l9a l9aVar10 = new l9a("ETHERNET", 9);
        l9a l9aVar11 = new l9a("MOBILE_FOTA", 10);
        l9a l9aVar12 = new l9a("MOBILE_IMS", 11);
        l9a l9aVar13 = new l9a("MOBILE_CBS", 12);
        l9a l9aVar14 = new l9a("WIFI_P2P", 13);
        l9a l9aVar15 = new l9a("MOBILE_IA", 14);
        l9a l9aVar16 = new l9a("MOBILE_EMERGENCY", 15);
        l9a l9aVar17 = new l9a("PROXY", 16);
        l9a l9aVar18 = new l9a("VPN", 17);
        l9a l9aVar19 = new l9a("NONE", 18);
        t = new l9a[]{l9aVar, l9aVar2, l9aVar3, l9aVar4, l9aVar5, l9aVar6, l9aVar7, l9aVar8, l9aVar9, l9aVar10, l9aVar11, l9aVar12, l9aVar13, l9aVar14, l9aVar15, l9aVar16, l9aVar17, l9aVar18, l9aVar19};
        SparseArray sparseArray = new SparseArray();
        q = sparseArray;
        sparseArray.put(0, l9aVar);
        sparseArray.put(1, l9aVar2);
        sparseArray.put(2, l9aVar3);
        sparseArray.put(3, l9aVar4);
        sparseArray.put(4, l9aVar5);
        sparseArray.put(5, l9aVar6);
        sparseArray.put(6, l9aVar7);
        sparseArray.put(7, l9aVar8);
        sparseArray.put(8, l9aVar9);
        sparseArray.put(9, l9aVar10);
        sparseArray.put(10, l9aVar11);
        sparseArray.put(11, l9aVar12);
        sparseArray.put(12, l9aVar13);
        sparseArray.put(13, l9aVar14);
        sparseArray.put(14, l9aVar15);
        sparseArray.put(15, l9aVar16);
        sparseArray.put(16, l9aVar17);
        sparseArray.put(17, l9aVar18);
        sparseArray.put(-1, l9aVar19);
    }

    public static l9a valueOf(String str) {
        return (l9a) Enum.valueOf(l9a.class, str);
    }

    public static l9a[] values() {
        return (l9a[]) t.clone();
    }
}
