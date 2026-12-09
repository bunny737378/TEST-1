package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class bt4 extends ojg implements gt5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt4(Object obj, Object obj2, Object obj3, Object obj4, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                break;
            case 14:
                break;
        }
        return ((bt4) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.B;
        switch (b) {
            case 0:
                return new bt4((byte) 0, ja3Var, this.z, (ArrayList) obj);
            case 1:
                return new bt4((qn8) this.z, (yth) this.A, (String) obj, ja3Var);
            case 2:
                return new bt4((qz8) this.y, (String) this.z, (t79) this.A, (Set) obj, ja3Var, (byte) 2);
            case 3:
                return new bt4((byte) 3, ja3Var, this.z, (ArrayList) obj);
            case 4:
                return new bt4((ip9) this.y, (wv0) this.z, (String) this.A, (dp9) obj, ja3Var, (byte) 4);
            case 5:
                return new bt4((w73) this.y, (zs6) this.z, (String) this.A, (x73) obj, ja3Var, (byte) 5);
            case 6:
                return new bt4((fua) obj, ja3Var);
            case 7:
                return new bt4((kgf) this.y, (cze) this.z, (kff) this.A, (Integer) obj, ja3Var, (byte) 7);
            case 8:
                return new bt4((p0a) this.y, (lpf) this.z, (ih0) this.A, (String) obj, ja3Var, (byte) 8);
            case 9:
                return new bt4((dze) this.y, (lpf) this.z, (ih0) this.A, (String) obj, ja3Var, (byte) 9);
            case 10:
                return new bt4((lpf) this.y, (y0f) this.z, (String) this.A, (ih0) obj, ja3Var, (byte) 10);
            case 11:
                return new bt4((lpf) this.y, (v0a) this.z, (String) this.A, (ih0) obj, ja3Var, (byte) 11);
            case 12:
                return new bt4((List) this.z, obj, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new bt4((List) this.z, obj, ja3Var, (byte) 13);
            case 14:
                return new bt4((List) this.z, obj, ja3Var, (byte) 14);
            default:
                return new bt4((poj) this.y, (Long) this.z, (nmj) this.A, (String) obj, ja3Var, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:219:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v8, types: [mp4] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Iterable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x02ab -> B:116:0x02ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:220:0x04fe -> B:221:0x0500). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 1328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bt4.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt4(qn8 qn8Var, yth ythVar, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 1;
        this.z = qn8Var;
        this.A = ythVar;
        this.B = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt4(fua fuaVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 6;
        this.B = fuaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt4(byte b, ja3 ja3Var, Object obj, ArrayList arrayList) {
        super(1, ja3Var);
        this.w = b;
        this.B = arrayList;
        this.z = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt4(List list, Object obj, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.z = list;
        this.B = obj;
    }
}
