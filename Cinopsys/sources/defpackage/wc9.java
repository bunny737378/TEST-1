package defpackage;

import android.graphics.Bitmap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wc9 extends fu5 implements gt5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc9(qza qzaVar, byte b) {
        super(1, qzaVar, qza.class, "onAvatarGif", "onAvatarGif(Ljava/lang/String;)V", 0);
        this.z = b;
        switch (b) {
            case 24:
                super(1, qzaVar, qza.class, "onCoverGif", "onCoverGif(Ljava/lang/String;)V", 0);
                break;
            case 25:
                super(1, qzaVar, qza.class, "onCoverRuleChosen", "onCoverRuleChosen(Lcom/cinopsys/movieshows/core/database/preferences/ProfileBackdropRule;)V", 0);
                break;
            case 26:
                super(1, qzaVar, qza.class, "onAvatarPlacement", "onAvatarPlacement(Lcom/cinopsys/movieshows/core/database/preferences/ImagePlacement;)V", 0);
                break;
            case 27:
                super(1, qzaVar, qza.class, "onCoverPlacement", "onCoverPlacement(Lcom/cinopsys/movieshows/core/database/preferences/ImagePlacement;)V", 0);
                break;
            case 28:
                super(1, qzaVar, qza.class, "onApplyConfirm", "onApplyConfirm(Ljava/util/Set;)V", 0);
                break;
            case 29:
                super(1, qzaVar, qza.class, "onCropResult", "onCropResult(Landroid/graphics/Bitmap;)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Integer num;
        Object value5;
        Object value6;
        Object value7;
        zfa zfaVarA;
        Object value8;
        Object value9;
        Object value10;
        Object value11;
        byte b = this.z;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b2 = 1;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                ((cd9) obj2).getClass();
                return Boolean.valueOf(cd9.n(th));
            case 1:
                qx9 qx9Var = (qx9) obj;
                qx9Var.getClass();
                ((l0a) obj2).E(qx9Var);
                return woiVar;
            case 2:
                qx9 qx9Var2 = (qx9) obj;
                qx9Var2.getClass();
                ((l0a) obj2).E(qx9Var2);
                return woiVar;
            case 3:
                jp2 jp2Var = (jp2) obj;
                jp2Var.getClass();
                ((f5a) obj2).e(jp2Var);
                return woiVar;
            case 4:
                String str = (String) obj;
                n5g n5gVar = ((f5a) obj2).e;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, c5a.a((c5a) value, null, str, null, null, false, null, null, null, false, null, false, false, null, false, null, 65531)));
                return woiVar;
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                f5a f5aVar = (f5a) obj2;
                f5aVar.getClass();
                n5g n5gVar2 = f5aVar.e;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, c5a.a((c5a) value2, null, null, null, null, false, str2, null, null, false, null, false, false, null, false, null, 65471)));
                return woiVar;
            case 6:
                String str3 = (String) obj;
                str3.getClass();
                f5a f5aVar2 = (f5a) obj2;
                f5aVar2.getClass();
                n5g n5gVar3 = f5aVar2.e;
                do {
                    value3 = n5gVar3.getValue();
                } while (!n5gVar3.i(value3, c5a.a((c5a) value3, null, null, null, null, false, null, null, str3, false, null, false, false, null, false, null, 65279)));
                return woiVar;
            case 7:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n5g n5gVar4 = ((f5a) obj2).e;
                do {
                    value4 = n5gVar4.getValue();
                } while (!n5gVar4.i(value4, c5a.a((c5a) value4, null, null, null, null, false, null, null, null, zBooleanValue, null, false, false, null, false, null, 65023)));
                return woiVar;
            case 8:
                jp2 jp2Var2 = (jp2) obj;
                jp2Var2.getClass();
                ((f5a) obj2).e(jp2Var2);
                return woiVar;
            case 9:
                j5a j5aVar = (j5a) obj2;
                gqi gqiVar = j5aVar.a;
                int iIntValue = ((Number) gqiVar.a.a(obj)).intValue();
                String str4 = (String) ql2.N0(iIntValue - (gqiVar.b ? 1 : 0), j5aVar.b);
                return str4 == null ? tb2.q(lra.t(iIntValue, "The value ", " of "), gqiVar.d, " does not have a corresponding string representation") : str4;
            case 10:
                ((l8a) obj2).l(((Number) obj).intValue());
                return woiVar;
            case 11:
                Integer num2 = (Integer) obj;
                l8a l8aVar = (l8a) obj2;
                n5g n5gVar5 = l8aVar.h;
                gx4 gx4Var = ((c8a) n5gVar5.getValue()).e;
                if (gx4Var != null && (num = gx4Var.c) != null) {
                    int iIntValue2 = num.intValue();
                    String str5 = gx4Var.a.q;
                    if (str5 != null) {
                        do {
                            value5 = n5gVar5.getValue();
                        } while (!n5gVar5.i(value5, c8a.a((c8a) value5, null, null, null, null, null, null, 0, 0, 239)));
                        i53.A(e9e.r(l8aVar), null, null, new ao9(l8aVar, gx4Var, str5, iIntValue2, num2, (ja3) null), 3);
                    }
                }
                return woiVar;
            case 12:
                String str6 = (String) obj;
                str6.getClass();
                ((l8a) obj2).r(str6);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                l8a l8aVar2 = (l8a) obj2;
                l8aVar2.getClass();
                n5g n5gVar6 = l8aVar2.h;
                ll8 ll8Var = ((c8a) n5gVar6.getValue()).d;
                if (ll8Var != null) {
                    do {
                        value6 = n5gVar6.getValue();
                    } while (!n5gVar6.i(value6, c8a.a((c8a) value6, null, null, null, null, null, null, 0, 0, 247)));
                    l8aVar2.e(ll8Var.a, qh9Var);
                }
                return woiVar;
            case 14:
                ((ega) obj2).g((wh9) obj);
                return woiVar;
            case 15:
                String str7 = (String) obj;
                str7.getClass();
                ega egaVar = (ega) obj2;
                egaVar.getClass();
                n5g n5gVar7 = egaVar.g;
                do {
                    value7 = n5gVar7.getValue();
                    zfaVarA = zfa.a((zfa) value7, null, null, null, false, str7, null, 0, null, false, 991);
                } while (!n5gVar7.i(value7, zfa.a(zfaVarA, null, ega.e(zfaVarA), null, false, null, null, 0, null, false, 1021)));
                return woiVar;
            case 16:
                bea beaVar = (bea) obj;
                beaVar.getClass();
                ega egaVar2 = (ega) obj2;
                egaVar2.getClass();
                n5g n5gVar8 = egaVar2.g;
                do {
                    value8 = n5gVar8.getValue();
                } while (!n5gVar8.i(value8, zfa.a((zfa) value8, null, null, null, false, null, beaVar, 0, null, false, 959)));
                return woiVar;
            case 17:
                bea beaVar2 = (bea) obj;
                beaVar2.getClass();
                ega egaVar3 = (ega) obj2;
                egaVar3.getClass();
                n5g n5gVar9 = egaVar3.g;
                do {
                    value9 = n5gVar9.getValue();
                } while (!n5gVar9.i(value9, zfa.a((zfa) value9, null, null, null, false, null, null, 0, beaVar2, false, 767)));
                return woiVar;
            case 18:
                return ((nfc) obj2).q.get(obj);
            case 19:
                return Boolean.valueOf(((jpb) obj2).test(obj));
            case 20:
                ((oji) obj2).getClass();
                return Boolean.TRUE;
            case 21:
                pl2 pl2Var = (pl2) obj;
                pl2Var.getClass();
                qza qzaVar = (qza) obj2;
                qzaVar.getClass();
                i53.A(e9e.r(qzaVar), null, null, new nza(qzaVar, pl2Var, ja3Var, objArr == true ? 1 : 0), 3);
                return woiVar;
            case 22:
                pl2 pl2Var2 = (pl2) obj;
                pl2Var2.getClass();
                qza qzaVar2 = (qza) obj2;
                qzaVar2.getClass();
                i53.A(e9e.r(qzaVar2), null, null, new nza(qzaVar2, pl2Var2, ja3Var, b2), 3);
                return woiVar;
            case 23:
                String str8 = (String) obj;
                str8.getClass();
                qza qzaVar3 = (qza) obj2;
                qzaVar3.getClass();
                i53.A(e9e.r(qzaVar3), null, null, new kza(qzaVar3, str8, ja3Var, objArr2 == true ? 1 : 0), 3);
                return woiVar;
            case 24:
                String str9 = (String) obj;
                str9.getClass();
                qza qzaVar4 = (qza) obj2;
                qzaVar4.getClass();
                i53.A(e9e.r(qzaVar4), null, null, new kza(qzaVar4, str9, ja3Var, b2), 3);
                return woiVar;
            case 25:
                qub qubVar = (qub) obj;
                qubVar.getClass();
                qza qzaVar5 = (qza) obj2;
                qzaVar5.getClass();
                i53.A(e9e.r(qzaVar5), null, null, new ii((byte) 17, ja3Var, qzaVar5, qubVar), 3);
                return woiVar;
            case 26:
                ev6 ev6Var = (ev6) obj;
                ev6Var.getClass();
                qza qzaVar6 = (qza) obj2;
                qzaVar6.getClass();
                i53.A(e9e.r(qzaVar6), null, null, new l6((byte) 26, ja3Var, (Object) qzaVar6, (Object) ev6Var), 3);
                return woiVar;
            case 27:
                ev6 ev6Var2 = (ev6) obj;
                ev6Var2.getClass();
                qza qzaVar7 = (qza) obj2;
                qzaVar7.getClass();
                boolean z = qzaVar7.a0 != null;
                qzaVar7.a0 = null;
                i53.A(e9e.r(qzaVar7), null, null, new kg0(qzaVar7, ev6Var2, z, (ja3) null), 3);
                return woiVar;
            case 28:
                Set set = (Set) obj;
                set.getClass();
                qza qzaVar8 = (qza) obj2;
                qzaVar8.getClass();
                wxa wxaVar = qzaVar8.R;
                if (wxaVar != null) {
                    ja3 ja3Var2 = null;
                    qzaVar8.R = null;
                    n5g n5gVar10 = qzaVar8.L;
                    do {
                        value10 = n5gVar10.getValue();
                    } while (!n5gVar10.i(value10, pxa.a((pxa) value10, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -129, -1, 33554431)));
                    i53.A(e9e.r(qzaVar8), null, null, new it7(qzaVar8, wxaVar, set, ja3Var2, (byte) 27), 3);
                }
                return woiVar;
            default:
                Bitmap bitmap = (Bitmap) obj;
                bitmap.getClass();
                qza qzaVar9 = (qza) obj2;
                qzaVar9.getClass();
                n5g n5gVar11 = qzaVar9.L;
                do {
                    value11 = n5gVar11.getValue();
                } while (!n5gVar11.i(value11, pxa.a((pxa) value11, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -65, -1, 33554431)));
                i53.A(e9e.r(qzaVar9), null, null, new l6((Object) qzaVar9, (Object) bitmap, false, (ja3) null, (byte) 27), 3);
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc9(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }
}
