package defpackage;

import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class y53 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y53(Collection collection, boolean z, pub pubVar, eub eubVar, String str, qub qubVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 5;
        this.z = collection;
        this.x = z;
        this.A = pubVar;
        this.B = eubVar;
        this.C = str;
        this.D = qubVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 2:
                return ((y53) v((ja3) obj2, (Integer) obj)).x(woiVar);
            case 3:
                return ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 5:
                ((y53) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 6:
                return ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((y53) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                return ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((y53) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((y53) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.C;
        switch (b) {
            case 0:
                y53 y53Var = new y53((o78) this.B, (na6) obj3, (bdk) obj2, ja3Var, (byte) 0);
                y53Var.y = obj;
                return y53Var;
            case 1:
                y53 y53Var2 = new y53(this.z, this.A, this.B, obj3, obj2, ja3Var, (byte) 1);
                y53Var2.y = obj;
                return y53Var2;
            case 2:
                y53 y53Var3 = new y53(this.z, this.A, this.B, obj3, obj2, ja3Var, (byte) 2);
                y53Var3.y = obj;
                return y53Var3;
            case 3:
                return new y53((cyf) this.z, (String) this.A, (String) this.y, (l8a) this.B, (e4a) obj3, (c4b) obj2, ja3Var, (byte) 3);
            case 4:
                y53 y53Var4 = new y53(this.z, this.A, this.B, obj3, obj2, ja3Var, (byte) 4);
                y53Var4.y = obj;
                return y53Var4;
            case 5:
                y53 y53Var5 = new y53((Collection) this.z, this.x, (pub) this.A, (eub) this.B, (String) obj3, (qub) obj2, ja3Var);
                y53Var5.y = obj;
                return y53Var5;
            case 6:
                return new y53((qx3) this.z, (List) this.A, (yec) this.y, (gt5) this.B, (e4a) obj3, (e4a) obj2, ja3Var, (byte) 6);
            case 7:
                y53 y53Var6 = new y53((byte) 7, ja3Var, (fmd) obj3, (ArrayList) obj2);
                y53Var6.y = obj;
                return y53Var6;
            case 8:
                y53 y53Var7 = new y53(this.z, this.A, this.B, obj3, obj2, ja3Var, (byte) 8);
                y53Var7.y = obj;
                return y53Var7;
            case 9:
                y53 y53Var8 = new y53((byte) 9, ja3Var, (xwf) obj3, (ArrayList) obj2);
                y53Var8.y = obj;
                return y53Var8;
            case 10:
                y53 y53Var9 = new y53((byte) 10, ja3Var, this.A, this.B, obj3, (String) obj2);
                y53Var9.y = obj;
                return y53Var9;
            case 11:
                y53 y53Var10 = new y53((List) this.B, (j8i) obj3, (String) obj2, ja3Var, (byte) 11);
                y53Var10.y = obj;
                return y53Var10;
            case 12:
                y53 y53Var11 = new y53((byte) 12, ja3Var, this.A, this.B, obj3, (String) obj2);
                y53Var11.y = obj;
                return y53Var11;
            default:
                return new y53((cyf) this.A, (Resources) this.y, (m7j) this.B, (fj3) obj3, (e4a) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x016f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r1v39, types: [jjd] */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0184 -> B:59:0x0186). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r26) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y53.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y53(byte b, ja3 ja3Var, Object obj, ArrayList arrayList) {
        super(2, ja3Var);
        this.w = b;
        this.C = obj;
        this.D = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y53(cyf cyfVar, Resources resources, m7j m7jVar, fj3 fj3Var, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 13;
        this.A = cyfVar;
        this.y = resources;
        this.B = m7jVar;
        this.C = fj3Var;
        this.D = e4aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y53(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = obj;
        this.C = obj2;
        this.D = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y53(Object obj, Object obj2, Object obj3, Object obj4, e4a e4aVar, e4a e4aVar2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.y = obj3;
        this.B = obj4;
        this.C = e4aVar;
        this.D = e4aVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y53(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.B = obj3;
        this.C = obj4;
        this.D = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y53(byte b, ja3 ja3Var, Object obj, Object obj2, Object obj3, String str) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
        this.C = obj3;
        this.D = str;
    }
}
