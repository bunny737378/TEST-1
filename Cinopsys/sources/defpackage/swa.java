package defpackage;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class swa implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qza t;

    public /* synthetic */ swa(qza qzaVar, byte b) {
        this.q = b;
        this.t = qzaVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        byte b = this.q;
        ja3 ja3Var = null;
        qza qzaVar = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    qzaVar.getClass();
                    d98 d98Var = qzaVar.x;
                    d98Var.getClass();
                    if (e77.i(d98Var.a.getContentResolver().getType(uri), "image/gif")) {
                        i53.A(e9e.r(qzaVar), null, null, new lza(qzaVar, uri, ja3Var, (byte) 1), 3);
                    } else {
                        n5g n5gVar = qzaVar.L;
                        do {
                            value = n5gVar.getValue();
                        } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, uri.toString(), null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -65, -1, 33554431)));
                    }
                }
                break;
            case 1:
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    qzaVar.getClass();
                    i53.A(e9e.r(qzaVar), null, null, new lza(qzaVar, uri2, ja3Var, (byte) 0), 3);
                }
                break;
            case 2:
                String str = (String) obj;
                str.getClass();
                qzaVar.p(eub.t, str);
                break;
            case 3:
                bea beaVar = (bea) obj;
                beaVar.getClass();
                n5g n5gVar2 = qzaVar.L;
                do {
                    value2 = n5gVar2.getValue();
                    List list = kfa.r;
                } while (!n5gVar2.i(value2, pxa.a((pxa) value2, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, beaVar, v7h.g0(qzaVar.b), null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -1, 33554383)));
                break;
            case 4:
                bea beaVar2 = (bea) obj;
                beaVar2.getClass();
                n5g n5gVar3 = qzaVar.L;
                do {
                    value3 = n5gVar3.getValue();
                } while (!n5gVar3.i(value3, pxa.a((pxa) value3, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, beaVar2, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -1, 33554367)));
                break;
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                qza qzaVar2 = this.t;
                bea beaVar3 = ((pxa) qzaVar2.L.getValue()).o0;
                if (beaVar3 != null) {
                    i53.A(e9e.r(qzaVar2), null, null, new ii(beaVar3, qzaVar2, str2, null, (byte) 19), 3);
                }
                break;
            case 6:
                ne6 ne6Var = (ne6) obj;
                ne6Var.getClass();
                i53.A(e9e.r(qzaVar), null, null, new l6((byte) 28, ja3Var, (Object) qzaVar, (Object) ne6Var), 3);
                break;
            case 7:
                qzaVar.n(new pwa(((Integer) obj).intValue()));
                break;
            case 8:
                qti qtiVar = (qti) obj;
                qtiVar.getClass();
                n5g n5gVar4 = qzaVar.L;
                while (true) {
                    Object value7 = n5gVar4.getValue();
                    qti qtiVar2 = qtiVar;
                    if (!n5gVar4.i(value7, pxa.a((pxa) value7, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, qtiVar2, qtiVar.c, qtiVar.d, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -1879048193, 33554431))) {
                        qtiVar = qtiVar2;
                    }
                    break;
                }
                break;
            case 9:
                Long l = (Long) obj;
                l.getClass();
                n5g n5gVar5 = qzaVar.L;
                do {
                    value4 = n5gVar5.getValue();
                } while (!n5gVar5.i(value4, pxa.a((pxa) value4, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, l, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -1, 33554430)));
                break;
            case 10:
                String str3 = (String) obj;
                str3.getClass();
                n5g n5gVar6 = qzaVar.L;
                do {
                    value5 = n5gVar6.getValue();
                } while (!n5gVar6.i(value5, pxa.a((pxa) value5, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, str3, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -536870913, 33554431)));
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n5g n5gVar7 = qzaVar.L;
                do {
                    value6 = n5gVar7.getValue();
                } while (!n5gVar7.i(value6, pxa.a((pxa) value6, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, zBooleanValue, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -1073741825, 33554431)));
                break;
        }
        return woiVar;
    }
}
