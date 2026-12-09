package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mkc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vkc t;

    public /* synthetic */ mkc(vkc vkcVar, byte b) {
        this.q = b;
        this.t = vkcVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        vkc vkcVar = this.t;
        switch (b) {
            case 0:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                ayc.w(ujcVar);
                if (ujcVar != it6.k) {
                    bm0 bm0Var = vkcVar.m0;
                    bm0Var.getClass();
                    bm0Var.c.get();
                }
                ArrayList arrayList = new ArrayList();
                synchronized (vkcVar.i0) {
                    vkcVar.j0 = false;
                    while (!vkcVar.k0.isEmpty()) {
                        okc okcVar = (okc) vkcVar.k0.remove(0);
                        if (!(okcVar instanceof okc)) {
                            throw new wv2();
                        }
                        arrayList.add(okcVar);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((okc) obj2).a().j(false);
                }
                return woi.a;
            case 1:
                if (!((Boolean) obj).booleanValue()) {
                    vkcVar.H.n(vkcVar.f(), null);
                }
                return woi.a;
            default:
                String str = (String) obj;
                str.getClass();
                vkcVar.h0 = str;
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), String.format("Billing connected with country code: %s", Arrays.copyOf(new Object[]{str}, 1)));
                }
                return woi.a;
        }
    }
}
