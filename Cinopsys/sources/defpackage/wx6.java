package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wx6 implements vfg {
    public final ArrayList q;

    public final synchronized List a() {
        return Collections.unmodifiableList(new ArrayList(this.q));
    }

    public final synchronized boolean b(List list) {
        this.q.clear();
        if (list.size() <= 128) {
            return this.q.addAll(list);
        }
        Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
        return this.q.addAll(list.subList(0, 128));
    }

    @Override // defpackage.vfg
    public final /* synthetic */ Object get() {
        Object obj = zal.i;
        return new iik(this.q);
    }

    public /* synthetic */ wx6(ArrayList arrayList) {
        this.q = arrayList;
    }

    public wx6() {
        this.q = new ArrayList();
    }
}
