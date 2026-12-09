package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iw2 implements and {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iw2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.and
    public final Bundle a() {
        k3b[] k3bVarArr;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                nw2 nw2Var = ((pw2) obj).A;
                nw2Var.getClass();
                LinkedHashMap linkedHashMap = nw2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(nw2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(nw2Var.g));
                return bundle;
            case 1:
                Map mapD = ((ikd) obj).d();
                Bundle bundleV = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
                bundleV.putParcelable("androidx.compose.ui.platform.DisposableSaveableStateRegistry", new z3b(mapD));
                return bundleV;
            case 2:
                lq5 lq5Var = (lq5) obj;
                while (lq5.o(lq5Var.n())) {
                }
                lq5Var.O.d(cs7.ON_STOP);
                return new Bundle();
            case 3:
                return ((wq5) obj).Q();
            default:
                bm2 bm2Var = (bm2) obj;
                for (Map.Entry entry : jk8.c0((LinkedHashMap) bm2Var.w).entrySet()) {
                    bm2Var.s((String) entry.getKey(), ((n5g) entry.getValue()).getValue());
                }
                for (Map.Entry entry2 : jk8.c0((LinkedHashMap) bm2Var.u).entrySet()) {
                    bm2Var.s((String) entry2.getKey(), ((and) entry2.getValue()).a());
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) bm2Var.t;
                if (linkedHashMap2.isEmpty()) {
                    k3bVarArr = new k3b[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap2.size());
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        arrayList.add(new k3b((String) entry3.getKey(), entry3.getValue()));
                    }
                    k3bVarArr = (k3b[]) arrayList.toArray(new k3b[0]);
                }
                return jn4.v((k3b[]) Arrays.copyOf(k3bVarArr, k3bVarArr.length));
        }
    }
}
