package defpackage;

import android.os.Bundle;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class by2 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ by2(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return dx2.Companion.serializer();
            case 1:
                return dx2.Companion.serializer();
            case 2:
                return dx2.Companion.serializer();
            case 3:
                return bf3.n("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.EqualityOperator", my2.values(), new String[]{"=", "!="}, new Annotation[][]{null, null});
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
            case 14:
                return woiVar;
            case 15:
            case 16:
                return null;
            case 17:
                throw new IllegalStateException("No default size");
            case 18:
                return new Bundle();
            case 19:
                throw new IllegalStateException("No default context");
            case 20:
                return null;
            case 21:
                throw new IllegalStateException("No default glance id");
            case 22:
                zk4 zk4Var = v13.a;
                return al4.B;
            case 23:
                return ex2.INSTANCE.serializer();
            case 24:
                return jx2.Companion.serializer();
            case 25:
                return lx2.INSTANCE.serializer();
            case 26:
                return qx2.INSTANCE.serializer();
            case 27:
                return mx2.INSTANCE.serializer();
            case 28:
                return px2.Companion.serializer();
            default:
                return tx2.Companion.serializer();
        }
    }
}
