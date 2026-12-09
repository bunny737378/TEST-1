package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class nja extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ rja y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nja(rja rjaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = rjaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        rja rjaVar = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                nja njaVar = new nja(rjaVar, (ja3) obj2, (byte) 0);
                njaVar.x = zBooleanValue;
                njaVar.x(woiVar);
                return woiVar;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                nja njaVar2 = new nja(rjaVar, (ja3) obj2, (byte) 1);
                njaVar2.x = zBooleanValue2;
                njaVar2.x(woiVar);
                return woiVar;
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                nja njaVar3 = new nja(rjaVar, (ja3) obj2, (byte) 2);
                njaVar3.x = zBooleanValue3;
                njaVar3.x(woiVar);
                return woiVar;
            case 3:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                nja njaVar4 = new nja(rjaVar, (ja3) obj2, (byte) 3);
                njaVar4.x = zBooleanValue4;
                njaVar4.x(woiVar);
                return woiVar;
            case 4:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                nja njaVar5 = new nja(rjaVar, (ja3) obj2, (byte) 4);
                njaVar5.x = zBooleanValue5;
                njaVar5.x(woiVar);
                return woiVar;
            case 5:
                boolean zBooleanValue6 = ((Boolean) obj).booleanValue();
                nja njaVar6 = new nja(rjaVar, (ja3) obj2, (byte) 5);
                njaVar6.x = zBooleanValue6;
                njaVar6.x(woiVar);
                return woiVar;
            case 6:
                boolean zBooleanValue7 = ((Boolean) obj).booleanValue();
                nja njaVar7 = new nja(rjaVar, (ja3) obj2, (byte) 6);
                njaVar7.x = zBooleanValue7;
                njaVar7.x(woiVar);
                return woiVar;
            case 7:
                boolean zBooleanValue8 = ((Boolean) obj).booleanValue();
                nja njaVar8 = new nja(rjaVar, (ja3) obj2, (byte) 7);
                njaVar8.x = zBooleanValue8;
                njaVar8.x(woiVar);
                return woiVar;
            case 8:
                boolean zBooleanValue9 = ((Boolean) obj).booleanValue();
                nja njaVar9 = new nja(rjaVar, (ja3) obj2, (byte) 8);
                njaVar9.x = zBooleanValue9;
                njaVar9.x(woiVar);
                return woiVar;
            default:
                return ((nja) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rja rjaVar = this.y;
        switch (b) {
            case 0:
                nja njaVar = new nja(rjaVar, ja3Var, (byte) 0);
                njaVar.x = ((Boolean) obj).booleanValue();
                return njaVar;
            case 1:
                nja njaVar2 = new nja(rjaVar, ja3Var, (byte) 1);
                njaVar2.x = ((Boolean) obj).booleanValue();
                return njaVar2;
            case 2:
                nja njaVar3 = new nja(rjaVar, ja3Var, (byte) 2);
                njaVar3.x = ((Boolean) obj).booleanValue();
                return njaVar3;
            case 3:
                nja njaVar4 = new nja(rjaVar, ja3Var, (byte) 3);
                njaVar4.x = ((Boolean) obj).booleanValue();
                return njaVar4;
            case 4:
                nja njaVar5 = new nja(rjaVar, ja3Var, (byte) 4);
                njaVar5.x = ((Boolean) obj).booleanValue();
                return njaVar5;
            case 5:
                nja njaVar6 = new nja(rjaVar, ja3Var, (byte) 5);
                njaVar6.x = ((Boolean) obj).booleanValue();
                return njaVar6;
            case 6:
                nja njaVar7 = new nja(rjaVar, ja3Var, (byte) 6);
                njaVar7.x = ((Boolean) obj).booleanValue();
                return njaVar7;
            case 7:
                nja njaVar8 = new nja(rjaVar, ja3Var, (byte) 7);
                njaVar8.x = ((Boolean) obj).booleanValue();
                return njaVar8;
            case 8:
                nja njaVar9 = new nja(rjaVar, ja3Var, (byte) 8);
                njaVar9.x = ((Boolean) obj).booleanValue();
                return njaVar9;
            default:
                return new nja(rjaVar, ja3Var, (byte) 9);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        byte b = this.w;
        woi woiVar = woi.a;
        rja rjaVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                d26.N(obj);
                n5g n5gVar = rjaVar.g;
                while (true) {
                    Object value6 = n5gVar.getValue();
                    boolean z2 = z;
                    if (n5gVar.i(value6, mja.a((mja) value6, false, null, false, false, false, false, false, false, false, z2, 0, false, false, false, false, 32255))) {
                        return woiVar;
                    }
                    z = z2;
                }
                break;
            case 1:
                boolean z3 = this.x;
                d26.N(obj);
                n5g n5gVar2 = rjaVar.g;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, mja.a((mja) value, z3, null, false, false, false, false, false, false, false, false, 0, false, false, false, false, 32766)));
                return woiVar;
            case 2:
                boolean z4 = this.x;
                d26.N(obj);
                n5g n5gVar3 = rjaVar.g;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, mja.a((mja) value2, false, null, z4, false, false, false, false, false, false, false, 0, false, false, false, false, 32763)));
                return woiVar;
            case 3:
                boolean z5 = this.x;
                d26.N(obj);
                n5g n5gVar4 = rjaVar.g;
                do {
                    value3 = n5gVar4.getValue();
                } while (!n5gVar4.i(value3, mja.a((mja) value3, false, null, false, z5, false, false, false, false, false, false, 0, false, false, false, false, 32759)));
                return woiVar;
            case 4:
                boolean z6 = this.x;
                d26.N(obj);
                n5g n5gVar5 = rjaVar.g;
                while (true) {
                    Object value7 = n5gVar5.getValue();
                    boolean z7 = z6;
                    if (n5gVar5.i(value7, mja.a((mja) value7, false, null, false, false, z7, false, false, false, false, false, 0, false, false, false, false, 32751))) {
                        return woiVar;
                    }
                    z6 = z7;
                }
                break;
            case 5:
                boolean z8 = this.x;
                d26.N(obj);
                n5g n5gVar6 = rjaVar.g;
                while (true) {
                    Object value8 = n5gVar6.getValue();
                    boolean z9 = z8;
                    if (n5gVar6.i(value8, mja.a((mja) value8, false, null, false, false, false, z9, false, false, false, false, 0, false, false, false, false, 32735))) {
                        return woiVar;
                    }
                    z8 = z9;
                }
                break;
            case 6:
                boolean z10 = this.x;
                d26.N(obj);
                n5g n5gVar7 = rjaVar.g;
                do {
                    value4 = n5gVar7.getValue();
                } while (!n5gVar7.i(value4, mja.a((mja) value4, false, null, false, false, false, false, z10, false, false, false, 0, false, false, false, false, 32703)));
                return woiVar;
            case 7:
                boolean z11 = this.x;
                d26.N(obj);
                n5g n5gVar8 = rjaVar.g;
                while (true) {
                    Object value9 = n5gVar8.getValue();
                    boolean z12 = z11;
                    if (n5gVar8.i(value9, mja.a((mja) value9, false, null, false, false, false, false, false, z12, false, false, 0, false, false, false, false, 32639))) {
                        return woiVar;
                    }
                    z11 = z12;
                }
                break;
            case 8:
                boolean z13 = this.x;
                d26.N(obj);
                n5g n5gVar9 = rjaVar.g;
                do {
                    value5 = n5gVar9.getValue();
                } while (!n5gVar9.i(value5, mja.a((mja) value5, false, null, false, false, false, false, false, false, z13, false, 0, false, false, false, false, 32511)));
                return woiVar;
            default:
                cja cjaVar = rjaVar.f;
                boolean z14 = this.x;
                if (!z14) {
                    d26.N(obj);
                    if (!((mja) rjaVar.g.getValue()).a) {
                        return woiVar;
                    }
                    Context context = ((kck) cjaVar).a;
                    context.getClass();
                    if (Build.VERSION.SDK_INT < 33 || es.b(context, "android.permission.POST_NOTIFICATIONS") == 0) {
                        return woiVar;
                    }
                    csb csbVar = rjaVar.b;
                    this.x = true;
                    Object objE = csbVar.e(false, this);
                    jc3 jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((kck) cjaVar).a();
                return woiVar;
        }
    }
}
