package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t0i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ HashSet t;

    public /* synthetic */ t0i(HashSet hashSet, byte b) {
        this.q = b;
        this.t = hashSet;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        HashSet hashSet = this.t;
        String str = (String) obj;
        switch (b) {
            case 0:
                return Integer.valueOf(hashSet.contains(str) ? 1 : 0);
            default:
                return Integer.valueOf(hashSet.contains(str) ? 2 : 0);
        }
    }
}
