package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class a09 extends ojg implements gt5 {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w = 5;
    public byte x;
    public ArrayList y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a09(xqj xqjVar, ArrayList arrayList, ArrayList arrayList2, iqj iqjVar, ArrayList arrayList3, ja3 ja3Var) {
        super(1, ja3Var);
        this.C = xqjVar;
        this.y = arrayList;
        this.z = arrayList2;
        this.D = iqjVar;
        this.E = arrayList3;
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
        }
        return ((a09) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.E;
        switch (b) {
            case 0:
                return new a09((p09) this.D, (ArrayList) this.z, (Set) this.B, (Map) obj, ja3Var);
            case 1:
                return new a09(this.y, (LinkedHashSet) this.C, (f7i) this.D, (m1d) obj, ja3Var);
            case 2:
                return new a09(this.y, (rkj) this.D, (ArrayList) this.z, (ArrayList) obj, ja3Var);
            case 3:
                return new a09(this.y, (mlj) obj, ja3Var);
            case 4:
                return new a09((xqj) this.C, this.y, (ArrayList) this.z, (iqj) this.D, (ArrayList) obj, ja3Var);
            default:
                return new a09(this.y, (ArrayList) this.z, (ArrayList) this.C, (ArrayList) this.D, (qyj) obj, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:196:0x04e3 A[PHI: r2
      0x04e3: PHI (r2v9 java.util.Iterator) = 
      (r2v7 java.util.Iterator)
      (r2v8 java.util.Iterator)
      (r2v8 java.util.Iterator)
      (r2v8 java.util.Iterator)
      (r2v8 java.util.Iterator)
      (r2v14 java.util.Iterator)
     binds: [B:195:0x04da, B:226:0x0615, B:206:0x053e, B:208:0x0542, B:210:0x057b, B:193:0x04bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:198:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:200:0x050f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0523  */
    /* JADX WARN: Code duplicated, block: B:214:0x0589  */
    /* JADX WARN: Code duplicated, block: B:216:0x058f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0597  */
    /* JADX WARN: Code duplicated, block: B:222:0x059f  */
    /* JADX WARN: Code duplicated, block: B:224:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:262:0x0701  */
    /* JADX WARN: Code duplicated, block: B:267:0x0725 A[LOOP:16: B:266:0x0723->B:267:0x0725, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:270:0x074a  */
    /* JADX WARN: Code duplicated, block: B:275:0x0771  */
    /* JADX WARN: Code duplicated, block: B:280:0x0793  */
    /* JADX WARN: Code duplicated, block: B:339:0x077e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x076b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x0710 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x06ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x0375 -> B:86:0x0245). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:206:0x053e -> B:196:0x04e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:208:0x0542 -> B:196:0x04e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:210:0x057b -> B:196:0x04e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x0615 -> B:196:0x04e3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r42) {
        /*
            Method dump skipped, instruction units count: 1986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a09.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a09(p09 p09Var, ArrayList arrayList, Set set, Map map, ja3 ja3Var) {
        super(1, ja3Var);
        this.D = p09Var;
        this.z = arrayList;
        this.B = set;
        this.E = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a09(ArrayList arrayList, rkj rkjVar, ArrayList arrayList2, ArrayList arrayList3, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = arrayList;
        this.D = rkjVar;
        this.z = arrayList2;
        this.E = arrayList3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a09(ArrayList arrayList, mlj mljVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = arrayList;
        this.E = mljVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a09(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, qyj qyjVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = arrayList;
        this.z = arrayList2;
        this.C = arrayList3;
        this.D = arrayList4;
        this.E = qyjVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a09(ArrayList arrayList, LinkedHashSet linkedHashSet, f7i f7iVar, m1d m1dVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = arrayList;
        this.C = linkedHashSet;
        this.D = f7iVar;
        this.E = m1dVar;
    }
}
