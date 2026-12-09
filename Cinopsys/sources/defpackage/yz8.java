package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class yz8 extends ojg implements gt5 {
    public Object A;
    public byte B;
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ byte w;
    public Object x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz8(cqf cqfVar, cte cteVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, LinkedHashMap linkedHashMap, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 2;
        this.y = cqfVar;
        this.z = cteVar;
        this.C = arrayList;
        this.D = arrayList2;
        this.E = arrayList3;
        this.F = arrayList4;
        this.x = arrayList5;
        this.G = linkedHashMap;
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
        }
        return ((yz8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.G;
        switch (b) {
            case 0:
                return new yz8((ArrayList) this.D, (p09) this.z, (ArrayList) this.E, (LinkedHashMap) obj, ja3Var);
            case 1:
                return new yz8((ArrayList) this.C, (j1d) this.E, (p09) this.F, (w1) obj, ja3Var);
            case 2:
                return new yz8((cqf) this.y, (cte) this.z, (ArrayList) this.C, (ArrayList) this.D, (ArrayList) this.E, (ArrayList) this.F, (ArrayList) this.x, (LinkedHashMap) obj, ja3Var);
            case 3:
                return new yz8((List) this.x, (LinkedHashSet) this.z, (Set) this.F, (f7i) obj, ja3Var, (byte) 3);
            case 4:
                return new yz8((ArrayList) this.C, (ArrayList) this.D, (f7i) this.F, (de6) this.x, (wh9) obj, ja3Var);
            case 5:
                return new yz8((List) this.x, (LinkedHashSet) this.z, (Set) this.F, (f7i) obj, ja3Var, (byte) 5);
            case 6:
                return new yz8((v2j) this.D, (String) this.E, (ze) this.y, (String) this.z, (Integer) this.A, (Integer) this.x, (Set) obj, ja3Var);
            default:
                return new yz8((rkj) obj, (ArrayList) this.C, (ArrayList) this.D, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:165:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:167:0x0615  */
    /* JADX WARN: Code duplicated, block: B:170:0x0620  */
    /* JADX WARN: Code duplicated, block: B:172:0x062d  */
    /* JADX WARN: Code duplicated, block: B:183:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:185:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:189:0x0712  */
    /* JADX WARN: Code duplicated, block: B:208:0x07b5 A[PHI: r3
      0x07b5: PHI (r3v4 yz8) = (r3v3 yz8), (r3v0 yz8) binds: [B:207:0x07b3, B:202:0x0772] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:213:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:216:0x0802  */
    /* JADX WARN: Code duplicated, block: B:219:0x0815  */
    /* JADX WARN: Code duplicated, block: B:225:0x0855  */
    /* JADX WARN: Code duplicated, block: B:231:0x0896  */
    /* JADX WARN: Code duplicated, block: B:248:0x0932  */
    /* JADX WARN: Code duplicated, block: B:251:0x0953  */
    /* JADX WARN: Code duplicated, block: B:271:0x0a16 A[PHI: r2 r6 r7 r9
      0x0a16: PHI (r2v11 java.util.List) = (r2v5 java.util.List), (r2v17 java.util.List) binds: [B:270:0x09fd, B:301:0x0b3a] A[DONT_GENERATE, DONT_INLINE]
      0x0a16: PHI (r6v12 java.lang.String) = (r6v7 java.lang.String), (r6v30 java.lang.String) binds: [B:270:0x09fd, B:301:0x0b3a] A[DONT_GENERATE, DONT_INLINE]
      0x0a16: PHI (r7v9 java.util.Iterator) = (r7v5 java.util.Iterator), (r7v10 java.util.Iterator) binds: [B:270:0x09fd, B:301:0x0b3a] A[DONT_GENERATE, DONT_INLINE]
      0x0a16: PHI (r9v11 p09) = (r9v6 p09), (r9v13 p09) binds: [B:270:0x09fd, B:301:0x0b3a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:281:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:283:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:285:0x0a71 A[LOOP:12: B:284:0x0a6f->B:285:0x0a71, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:291:0x0a99  */
    /* JADX WARN: Code duplicated, block: B:294:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:299:0x0add  */
    /* JADX WARN: Code duplicated, block: B:306:0x0b4d  */
    /* JADX WARN: Code duplicated, block: B:312:0x0b7e A[LOOP:7: B:310:0x0b78->B:312:0x0b7e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:315:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:319:0x0bdf  */
    /* JADX WARN: Code duplicated, block: B:325:0x0c0d  */
    /* JADX WARN: Code duplicated, block: B:328:0x0c21  */
    /* JADX WARN: Code duplicated, block: B:330:0x0c39  */
    /* JADX WARN: Code duplicated, block: B:331:0x0c3c  */
    /* JADX WARN: Code duplicated, block: B:335:0x0c63  */
    /* JADX WARN: Code duplicated, block: B:337:0x0c79  */
    /* JADX WARN: Code duplicated, block: B:338:0x0c7c  */
    /* JADX WARN: Code duplicated, block: B:341:0x0c86  */
    /* JADX WARN: Code duplicated, block: B:342:0x0c92  */
    /* JADX WARN: Code duplicated, block: B:345:0x0c9e  */
    /* JADX WARN: Code duplicated, block: B:348:0x0cad  */
    /* JADX WARN: Code duplicated, block: B:352:0x0cd3  */
    /* JADX WARN: Code duplicated, block: B:356:0x0cf1  */
    /* JADX WARN: Code duplicated, block: B:367:0x08cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[LOOP:1: B:229:0x0890->B:369:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x08cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:? A[LOOP:2: B:223:0x084f->B:373:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x08cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:? A[LOOP:3: B:217:0x080f->B:377:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x0ada A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x0b5b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x0b47 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x0bf4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x0bd9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x0cbb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x0ca7 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x038f -> B:127:0x0483). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x03ca -> B:114:0x03cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x0477 -> B:126:0x047e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:189:0x0712 -> B:190:0x0718). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x07fe -> B:215:0x0800). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:249:0x094b -> B:250:0x094d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:323:0x0c09 -> B:268:0x09dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0137 -> B:26:0x00da). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r57) {
        /*
            Method dump skipped, instruction units count: 3452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz8.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz8(v2j v2jVar, String str, ze zeVar, String str2, Integer num, Integer num2, Set set, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 6;
        this.D = v2jVar;
        this.E = str;
        this.y = zeVar;
        this.z = str2;
        this.A = num;
        this.x = num2;
        this.G = set;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz8(rkj rkjVar, ArrayList arrayList, ArrayList arrayList2, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 7;
        this.G = rkjVar;
        this.C = arrayList;
        this.D = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz8(ArrayList arrayList, p09 p09Var, ArrayList arrayList2, LinkedHashMap linkedHashMap, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 0;
        this.D = arrayList;
        this.z = p09Var;
        this.E = arrayList2;
        this.G = linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz8(ArrayList arrayList, j1d j1dVar, p09 p09Var, w1 w1Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 1;
        this.C = arrayList;
        this.E = j1dVar;
        this.F = p09Var;
        this.G = w1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz8(ArrayList arrayList, ArrayList arrayList2, f7i f7iVar, de6 de6Var, wh9 wh9Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 4;
        this.C = arrayList;
        this.D = arrayList2;
        this.F = f7iVar;
        this.x = de6Var;
        this.G = wh9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz8(List list, LinkedHashSet linkedHashSet, Set set, f7i f7iVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.x = list;
        this.z = linkedHashSet;
        this.F = set;
        this.G = f7iVar;
    }
}
