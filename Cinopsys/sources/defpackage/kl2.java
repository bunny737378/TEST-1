package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class kl2 extends ojg implements gt5 {
    public Object A;
    public Object B;
    public final /* synthetic */ byte w;
    public Object x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl2(String str, xqj xqjVar, String str2, ArrayList arrayList, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 8;
        this.B = str;
        this.z = xqjVar;
        this.A = str2;
        this.x = arrayList;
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
        }
        return ((kl2) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new kl2((byte) 0, ja3Var, (ll2) this.A, (String) this.B);
            case 1:
                return new kl2((byte) 1, ja3Var, (cr7) this.A, (List) this.B);
            case 2:
                return new kl2((Integer) this.z, (String) this.B, (wh9) this.A, (ep8) this.x, ja3Var);
            case 3:
                return new kl2(this.B, ja3Var, (byte) 3);
            case 4:
                return new kl2(this.B, ja3Var, (byte) 4);
            case 5:
                return new kl2((ArrayList) this.z, (w7f) this.A, (cte) this.x, (Set) this.B, ja3Var, (byte) 5);
            case 6:
                return new kl2((v2j) this.A, (String) this.x, ja3Var);
            case 7:
                return new kl2((s2k) this.z, (xqj) this.A, (s2k) this.x, (ArrayList) this.B, ja3Var, (byte) 7);
            default:
                return new kl2((String) this.B, (xqj) this.z, (String) this.A, (ArrayList) this.x, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0373  */
    /* JADX WARN: Code duplicated, block: B:162:0x037f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0391  */
    /* JADX WARN: Code duplicated, block: B:168:0x039b  */
    /* JADX WARN: Code duplicated, block: B:171:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:174:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:177:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:183:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:187:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:189:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:192:0x0406  */
    /* JADX WARN: Code duplicated, block: B:193:0x0418  */
    /* JADX WARN: Code duplicated, block: B:195:0x041e  */
    /* JADX WARN: Code duplicated, block: B:198:0x042b  */
    /* JADX WARN: Code duplicated, block: B:201:0x0443  */
    /* JADX WARN: Code duplicated, block: B:205:0x044d  */
    /* JADX WARN: Code duplicated, block: B:209:0x045d  */
    /* JADX WARN: Code duplicated, block: B:211:0x0469  */
    /* JADX WARN: Code duplicated, block: B:212:0x046c  */
    /* JADX WARN: Code duplicated, block: B:218:0x048d  */
    /* JADX WARN: Code duplicated, block: B:222:0x049d  */
    /* JADX WARN: Code duplicated, block: B:224:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:225:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:231:0x04e5 A[LOOP:7: B:230:0x04e3->B:231:0x04e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x0596  */
    /* JADX WARN: Code duplicated, block: B:261:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:266:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:270:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:275:0x060a  */
    /* JADX WARN: Code duplicated, block: B:306:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:324:0x0713  */
    /* JADX WARN: Code duplicated, block: B:326:0x0745  */
    /* JADX WARN: Code duplicated, block: B:356:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:361:0x0815 A[PHI: r10 r13
      0x0815: PHI (r10v10 rmg) = (r10v7 rmg), (r10v11 rmg) binds: [B:360:0x0813, B:335:0x0771] A[DONT_GENERATE, DONT_INLINE]
      0x0815: PHI (r13v9 boolean) = (r13v6 boolean), (r13v10 boolean) binds: [B:360:0x0813, B:335:0x0771] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:363:0x0820 A[PHI: r1 r13
      0x0820: PHI (r1v9 java.lang.Object) = (r1v8 java.lang.Object), (r1v15 java.lang.Object) binds: [B:362:0x081e, B:334:0x0769] A[DONT_GENERATE, DONT_INLINE]
      0x0820: PHI (r13v11 boolean) = (r13v9 boolean), (r13v12 boolean) binds: [B:362:0x081e, B:334:0x0769] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:365:0x0828  */
    /* JADX WARN: Code duplicated, block: B:366:0x082a  */
    /* JADX WARN: Code duplicated, block: B:368:0x082d  */
    /* JADX WARN: Code duplicated, block: B:378:0x03da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x0446 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x0485 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x0457 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x04c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x0497 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x05fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x05e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x061e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x0608 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x05a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x0590 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x05be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:0x05ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0748 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:0x0746 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:? A[LOOP:12: B:322:0x070d->B:421:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x0840 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:? A[LOOP:13: B:354:0x07ec->B:425:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:233:0x0514 -> B:234:0x0516). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r43) {
        /*
            Method dump skipped, instruction units count: 2152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl2.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl2(v2j v2jVar, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 6;
        this.A = v2jVar;
        this.x = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl2(Integer num, String str, wh9 wh9Var, ep8 ep8Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 2;
        this.z = num;
        this.B = str;
        this.A = wh9Var;
        this.x = ep8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl2(Object obj, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.B = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl2(Object obj, Object obj2, Object obj3, Collection collection, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.x = obj3;
        this.B = collection;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl2(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(1, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
    }
}
