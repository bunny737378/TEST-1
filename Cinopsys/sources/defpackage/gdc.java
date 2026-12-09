package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class gdc implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yec t;
    public final /* synthetic */ hc3 u;

    public /* synthetic */ gdc(yec yecVar, hc3 hc3Var, byte b) {
        this.q = b;
        this.t = yecVar;
        this.u = hc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0350 A[LOOP:11: B:102:0x034e->B:103:0x0350, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x0361  */
    /* JADX WARN: Code duplicated, block: B:107:0x0369  */
    /* JADX WARN: Code duplicated, block: B:109:0x0375  */
    /* JADX WARN: Code duplicated, block: B:115:0x0398  */
    /* JADX WARN: Code duplicated, block: B:120:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:122:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:125:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:127:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:128:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:132:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:135:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:137:0x040e  */
    /* JADX WARN: Code duplicated, block: B:139:0x041a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0048  */
    /* JADX WARN: Code duplicated, block: B:141:0x042c  */
    /* JADX WARN: Code duplicated, block: B:144:0x044f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0452  */
    /* JADX WARN: Code duplicated, block: B:151:0x0461  */
    /* JADX WARN: Code duplicated, block: B:154:0x047a  */
    /* JADX WARN: Code duplicated, block: B:159:0x058f  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:174:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:178:0x05ed A[LOOP:18: B:176:0x05e7->B:178:0x05ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0610 A[LOOP:19: B:180:0x060a->B:182:0x0610, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x0635 A[LOOP:20: B:184:0x062f->B:186:0x0635, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:189:0x0653  */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:201:0x0694  */
    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    /* JADX WARN: Code duplicated, block: B:236:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:238:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:239:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a0 A[LOOP:24: B:21:0x009a->B:23:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:243:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:245:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:246:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:250:0x081b A[LOOP:27: B:249:0x0819->B:250:0x081b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x0848  */
    /* JADX WARN: Code duplicated, block: B:255:0x085b  */
    /* JADX WARN: Code duplicated, block: B:259:0x0873 A[LOOP:29: B:258:0x0871->B:259:0x0873, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:263:0x089a A[LOOP:30: B:261:0x0894->B:263:0x089a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:266:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:268:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:271:0x08da  */
    /* JADX WARN: Code duplicated, block: B:273:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:275:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:281:0x0915 A[LOOP:33: B:279:0x090f->B:281:0x0915, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:284:0x0929  */
    /* JADX WARN: Code duplicated, block: B:286:0x093b A[LOOP:34: B:285:0x0939->B:286:0x093b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:289:0x0959  */
    /* JADX WARN: Code duplicated, block: B:291:0x096c  */
    /* JADX WARN: Code duplicated, block: B:295:0x0984 A[LOOP:36: B:294:0x0982->B:295:0x0984, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:296:0x0995  */
    /* JADX WARN: Code duplicated, block: B:299:0x099f  */
    /* JADX WARN: Code duplicated, block: B:301:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:307:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ea A[LOOP:21: B:28:0x00e4->B:30:0x00ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:312:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:314:0x09f3  */
    /* JADX WARN: Code duplicated, block: B:317:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:319:0x0a0c  */
    /* JADX WARN: Code duplicated, block: B:320:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:324:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:327:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:329:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:331:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:332:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:334:0x0a67  */
    /* JADX WARN: Code duplicated, block: B:336:0x0a8a  */
    /* JADX WARN: Code duplicated, block: B:343:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:346:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:34:0x010f A[LOOP:22: B:32:0x0109->B:34:0x010f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:365:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:369:0x0c25 A[LOOP:43: B:367:0x0c1f->B:369:0x0c25, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:373:0x0c48 A[LOOP:44: B:371:0x0c42->B:373:0x0c48, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:377:0x0c6d A[LOOP:45: B:375:0x0c67->B:377:0x0c6d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:380:0x0c8b  */
    /* JADX WARN: Code duplicated, block: B:382:0x0c8f  */
    /* JADX WARN: Code duplicated, block: B:385:0x0c97  */
    /* JADX WARN: Code duplicated, block: B:387:0x0c9c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0136 A[LOOP:23: B:36:0x0130->B:38:0x0136, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:390:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x02cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x033a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:413:0x0327 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0382 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:0x0396 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x03eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x015c  */
    /* JADX WARN: Code duplicated, block: B:433:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x085e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x08d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x08fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0185  */
    /* JADX WARN: Code duplicated, block: B:474:0x096f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x09b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x09a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x09df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x09cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:486:0x0a21 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x09fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0196  */
    /* JADX WARN: Code duplicated, block: B:494:0x0a84 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x019a  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ee A[LOOP:2: B:59:0x01ec->B:60:0x01ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x021b  */
    /* JADX WARN: Code duplicated, block: B:65:0x022e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0246 A[LOOP:4: B:68:0x0244->B:69:0x0246, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x026d A[LOOP:5: B:71:0x0267->B:73:0x026d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x028e  */
    /* JADX WARN: Code duplicated, block: B:78:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:81:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:83:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:85:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:91:0x02e8 A[LOOP:8: B:89:0x02e2->B:91:0x02e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:95:0x030b A[LOOP:9: B:94:0x0309->B:95:0x030b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0329  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v62, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object a(ucc uccVar, ja3 ja3Var) {
        fdc fdcVar;
        Map map;
        ucc uccVar2;
        Map map2;
        v30 v30Var;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        boolean z2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size;
        int i;
        ArrayList arrayListF1;
        ArrayList arrayList5;
        int size2;
        int i2;
        HashSet hashSet;
        ArrayList arrayList6;
        int size3;
        int i3;
        ArrayList arrayList7;
        int size4;
        int i4;
        Set setD1;
        ArrayList arrayList8;
        Iterator it2;
        HashSet hashSet2;
        ArrayList arrayList9;
        int size5;
        int i5;
        ArrayList arrayList10;
        Iterator it3;
        ?? arrayList11;
        ArrayList arrayListF2;
        HashSet hashSet3;
        ArrayList arrayList12;
        int size6;
        int i6;
        ArrayList arrayList13;
        boolean z3;
        Object value;
        lcc lccVar;
        v2 v2VarK0;
        v2 v2VarK1;
        v2 v2VarK2;
        v2 v2VarK3;
        yec yecVar;
        ArrayList arrayList14;
        Iterator it4;
        ArrayList arrayList15;
        Iterator it5;
        ArrayList arrayList16;
        Iterator it6;
        List listY1;
        boolean z4;
        p4g p4gVar;
        p4g p4gVar2;
        mx6<l1f> mx6Var;
        Map mapB0;
        int size7;
        int i7;
        l1f l1fVarJ;
        oba obaVar;
        int i8;
        String str;
        ArrayList arrayList17;
        oba obaVar2;
        k3b k3bVar;
        Object obj;
        ArrayList arrayList18;
        int size8;
        int i9;
        Object obj2;
        ArrayList arrayList19;
        int size9;
        int i10;
        Set setD2;
        ArrayList arrayList20;
        int size10;
        int i11;
        int size11;
        int i12;
        Object obj3;
        ArrayList arrayList21;
        int size12;
        int i13;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object next;
        woi woiVar;
        cec cecVar;
        Object objA;
        int i14;
        v4c v4cVar;
        boolean z5;
        ArrayList arrayList22;
        Iterator it7;
        v4c v4cVar2;
        Map map3;
        ArrayList arrayList23;
        Iterator it8;
        ArrayList arrayList24;
        Iterator it9;
        ArrayList arrayList25;
        Iterator it10;
        Serializable serializableA;
        Map map4;
        ucc uccVar3;
        boolean z6;
        Map map5;
        v30 v30Var2;
        List list;
        boolean z7;
        List list2;
        ArrayList arrayList26;
        ArrayList arrayList27;
        Iterator it11;
        boolean z8;
        ArrayList arrayList28;
        ArrayList arrayList29;
        int size13;
        int i15;
        ArrayList arrayListF3;
        ArrayList arrayList30;
        int size14;
        int i16;
        HashSet hashSet4;
        ArrayList arrayList31;
        int size15;
        int i17;
        ArrayList arrayList32;
        int size16;
        int i18;
        Set setD3;
        ArrayList arrayList33;
        Iterator it12;
        HashSet hashSet5;
        ArrayList arrayList34;
        int size17;
        int i19;
        ArrayList arrayList35;
        Iterator it13;
        ?? arrayList36;
        ArrayList arrayListF4;
        HashSet hashSet6;
        ArrayList arrayList37;
        int size18;
        int i20;
        ArrayList arrayList38;
        boolean z9;
        Object value2;
        lcc lccVar2;
        v2 v2VarK4;
        v2 v2VarK5;
        v2 v2VarK6;
        mx6 mx6VarK0;
        yec yecVar2;
        ArrayList arrayList39;
        Iterator it14;
        ArrayList arrayList40;
        Iterator it15;
        ArrayList arrayList41;
        Iterator it16;
        List listY2;
        p4g p4gVar3;
        p4g p4gVar4;
        mx6<l1f> mx6Var2;
        Map mapB1;
        ArrayList arrayList42;
        int size19;
        int i21;
        l1f l1fVarJ2;
        oba obaVar3;
        String str2;
        ArrayList arrayList43;
        oba obaVar4;
        k3b k3bVar2;
        Object obj8;
        ArrayList arrayList44;
        int size20;
        int i22;
        Object obj9;
        ArrayList arrayList45;
        int size21;
        int i23;
        Set setD4;
        ArrayList arrayList46;
        int size22;
        int i24;
        int size23;
        int i25;
        Object obj10;
        ArrayList arrayList47;
        int size24;
        int i26;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object next2;
        ucc uccVar4 = uccVar;
        byte b = this.q;
        woi woiVar2 = woi.a;
        hc3 hc3Var = this.u;
        np4 np4Var = np4.q;
        v4c v4cVar3 = v4c.u;
        jc3 jc3Var = jc3.q;
        yec yecVar3 = this.t;
        mp4 mp4Var = mp4.q;
        switch (b) {
            case 0:
                vf7 vf7Var = yecVar3.a0;
                n5g n5gVar = yecVar3.R;
                hhi hhiVar = yecVar3.p;
                z6c z6cVar = yecVar3.c;
                if (ja3Var instanceof fdc) {
                    fdcVar = (fdc) ja3Var;
                    int i27 = fdcVar.z;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        fdcVar.z = i27 - Integer.MIN_VALUE;
                    } else {
                        fdcVar = new fdc(this, ja3Var);
                    }
                } else {
                    fdcVar = new fdc(this, ja3Var);
                }
                Object objA2 = fdcVar.x;
                int i28 = fdcVar.z;
                if (i28 == 0) {
                    d26.N(objA2);
                    List list3 = uccVar4.a;
                    ArrayList arrayList48 = new ArrayList(rl2.t0(list3, 10));
                    Iterator it17 = list3.iterator();
                    while (it17.hasNext()) {
                        arrayList48.add(((p1f) it17.next()).a);
                    }
                    boolean z10 = uccVar4.d;
                    v4c v4cVar4 = uccVar4.f;
                    fdcVar.v = uccVar4;
                    fdcVar.z = 1;
                    objA2 = z6cVar.g.a(z6cVar.d, arrayList48, z10, v4cVar4, fdcVar);
                    if (objA2 != jc3Var) {
                    }
                    return jc3Var;
                }
                if (i28 == 1) {
                    uccVar4 = fdcVar.v;
                    d26.N(objA2);
                } else {
                    if (i28 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    map = fdcVar.w;
                    uccVar2 = fdcVar.v;
                    d26.N(objA2);
                }
                map2 = (Map) objA2;
                List list4 = uccVar2.a;
                v30Var = uccVar2.h;
                List list5 = uccVar2.c;
                z = uccVar2.e;
                List list6 = uccVar2.b;
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                it = list4.iterator();
                while (it.hasNext()) {
                    Iterator it18 = it;
                    next = it18.next();
                    boolean z11 = z;
                    if (map.get(((p1f) next).a) != null) {
                        arrayList.add(next);
                    } else {
                        arrayList2.add(next);
                    }
                    it = it18;
                    z = z11;
                }
                z2 = z;
                arrayList3 = new ArrayList();
                arrayList4 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    int i29 = size;
                    obj7 = arrayList2.get(i);
                    int i30 = i + 1;
                    if (map2.get(((p1f) obj7).a) != null) {
                        arrayList3.add(obj7);
                    } else {
                        arrayList4.add(obj7);
                    }
                    size = i29;
                    i = i30;
                }
                arrayListF1 = ql2.f1(arrayList, arrayList4);
                arrayList5 = new ArrayList(rl2.t0(arrayListF1, 10));
                size2 = arrayListF1.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj15 = arrayListF1.get(i2);
                    i2++;
                    p1f p1fVar = (p1f) obj15;
                    arrayList5.add(vbb.g1(p1fVar, (lv4) map.get(p1fVar.a), map2, v30Var));
                    arrayListF1 = arrayListF1;
                }
                hashSet = new HashSet();
                arrayList6 = new ArrayList();
                size3 = arrayList5.size();
                i3 = 0;
                while (i3 < size3) {
                    obj6 = arrayList5.get(i3);
                    i3++;
                    ArrayList arrayList49 = arrayList5;
                    if (hashSet.add(((l1f) obj6).a)) {
                        arrayList6.add(obj6);
                    }
                    arrayList5 = arrayList49;
                }
                arrayList7 = new ArrayList(rl2.t0(arrayList6, 10));
                size4 = arrayList6.size();
                i4 = 0;
                while (i4 < size4) {
                    Object obj16 = arrayList6.get(i4);
                    i4++;
                    arrayList7.add(((l1f) obj16).a);
                }
                setD1 = ql2.D1(arrayList7);
                arrayList8 = new ArrayList(rl2.t0(list6, 10));
                it2 = list6.iterator();
                while (it2.hasNext()) {
                    arrayList8.add(vbb.d1((o0f) it2.next(), map2, v30Var));
                }
                hashSet2 = new HashSet();
                arrayList9 = new ArrayList();
                size5 = arrayList8.size();
                i5 = 0;
                while (i5 < size5) {
                    int i31 = size5;
                    obj5 = arrayList8.get(i5);
                    int i32 = i5 + 1;
                    if (hashSet2.add(((m0f) obj5).a)) {
                        arrayList9.add(obj5);
                    }
                    size5 = i31;
                    i5 = i32;
                }
                if (z2) {
                    arrayList21 = new ArrayList();
                    size12 = arrayList9.size();
                    i13 = 0;
                    while (i13 < size12) {
                        obj4 = arrayList9.get(i13);
                        i13++;
                        int i33 = size12;
                        if (!setD1.contains(((m0f) obj4).a)) {
                            arrayList21.add(obj4);
                        }
                        size12 = i33;
                    }
                    arrayList9 = arrayList21;
                }
                arrayList10 = new ArrayList(rl2.t0(list5, 10));
                it3 = list5.iterator();
                while (it3.hasNext()) {
                    arrayList10.add(vbb.f1((p1f) it3.next(), map2, v30Var, false));
                }
                if (uccVar2.f == v4cVar3) {
                    arrayList19 = new ArrayList(rl2.t0(arrayList10, 10));
                    size9 = arrayList10.size();
                    i10 = 0;
                    while (i10 < size9) {
                        Object obj17 = arrayList10.get(i10);
                        i10++;
                        arrayList19.add(((m0f) obj17).a);
                    }
                    setD2 = ql2.D1(arrayList19);
                    arrayList20 = new ArrayList();
                    size10 = arrayList3.size();
                    i11 = 0;
                    while (i11 < size10) {
                        obj3 = arrayList3.get(i11);
                        i11++;
                        ArrayList arrayList50 = arrayList3;
                        if (!setD2.contains(((p1f) obj3).a)) {
                            arrayList20.add(obj3);
                        }
                        arrayList3 = arrayList50;
                    }
                    arrayList11 = new ArrayList(rl2.t0(arrayList20, 10));
                    size11 = arrayList20.size();
                    i12 = 0;
                    while (i12 < size11) {
                        Object obj18 = arrayList20.get(i12);
                        i12++;
                        arrayList11.add(vbb.f1((p1f) obj18, map2, v30Var, true));
                    }
                } else {
                    arrayList11 = mp4Var;
                }
                arrayListF2 = ql2.f1(arrayList10, arrayList11);
                if (uccVar2.g) {
                    arrayList18 = new ArrayList();
                    size8 = arrayListF2.size();
                    i9 = 0;
                    while (i9 < size8) {
                        obj2 = arrayListF2.get(i9);
                        i9++;
                        if (!((m0f) obj2).z) {
                            arrayList18.add(obj2);
                        }
                    }
                    arrayListF2 = arrayList18;
                }
                hashSet3 = new HashSet();
                arrayList12 = new ArrayList();
                size6 = arrayListF2.size();
                i6 = 0;
                while (i6 < size6) {
                    obj = arrayListF2.get(i6);
                    i6++;
                    if (hashSet3.add(((m0f) obj).a)) {
                        arrayList12.add(obj);
                    }
                }
                if (hhiVar.i()) {
                    mx6Var = ((lcc) n5gVar.getValue()).j;
                    if (mx6Var != null) {
                        arrayList17 = new ArrayList();
                        for (l1f l1fVar : mx6Var) {
                            obaVar2 = l1fVar.i;
                            if (obaVar2 == null) {
                                k3bVar = null;
                            } else {
                                k3bVar = new k3b(lra.n(obaVar2.a, obaVar2.b, l1fVar.a, "-", "-"), obaVar2.c);
                            }
                            if (k3bVar != null) {
                                arrayList17.add(k3bVar);
                            }
                        }
                        mapB0 = jk8.b0(arrayList17);
                    } else {
                        mapB0 = np4Var;
                    }
                    if (mapB0.isEmpty()) {
                        arrayList13 = arrayList6;
                    } else {
                        arrayList13 = new ArrayList(rl2.t0(arrayList6, 10));
                        size7 = arrayList6.size();
                        i7 = 0;
                        while (i7 < size7) {
                            Object obj19 = arrayList6.get(i7);
                            i7++;
                            l1fVarJ = (l1f) obj19;
                            obaVar = l1fVarJ.i;
                            if (obaVar == null) {
                                i8 = size7;
                            } else {
                                i8 = size7;
                                str = (String) mapB0.get(lra.n(obaVar.a, obaVar.b, l1fVarJ.a, "-", "-"));
                                if (str != null) {
                                    l1fVarJ = l1f.j(l1fVarJ, null, null, null, oba.a(obaVar, str), null, null, null, null, false, 134217471);
                                }
                            }
                            arrayList13.add(l1fVarJ);
                            size7 = i8;
                        }
                    }
                } else {
                    arrayList13 = arrayList6;
                }
                if (z2 || list6.isEmpty() || !arrayList9.isEmpty()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                do {
                    value = n5gVar.getValue();
                    lccVar = (lcc) value;
                    v2VarK0 = ayc.k0(arrayList13);
                    v2VarK1 = ayc.k0(arrayList9);
                    v2VarK2 = ayc.k0(arrayList12);
                    v2VarK3 = lccVar.k;
                    if (v2VarK3 == null) {
                        v2VarK3 = ayc.k0(mp4Var);
                    }
                } while (!n5gVar.i(value, lcc.b(lccVar, false, null, null, null, null, null, false, z3, null, v2VarK0, v2VarK3, v2VarK1, v2VarK2, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -7809, -1, -1, -1, 7)));
                yecVar3.h();
                if (hhiVar.i() || ((p4gVar2 = vf7Var.m) != null && p4gVar2.c())) {
                    yecVar = yecVar3;
                } else {
                    ArrayList arrayList51 = new ArrayList();
                    int size25 = arrayList6.size();
                    int i34 = 0;
                    while (i34 < size25) {
                        Object obj20 = arrayList6.get(i34);
                        i34++;
                        l1f l1fVar2 = (l1f) obj20;
                        if (l1fVar2.i != null && l1fVar2.b != null) {
                            arrayList51.add(obj20);
                        }
                    }
                    if (arrayList51.isEmpty()) {
                        yecVar = yecVar3;
                    } else {
                        yecVar = yecVar3;
                        i53.A(hc3Var, null, null, new ycc(yecVar, arrayList51, null, (byte) 1), 3);
                    }
                }
                List list7 = uccVar2.a;
                arrayList14 = new ArrayList(rl2.t0(list7, 10));
                it4 = list7.iterator();
                while (it4.hasNext()) {
                    arrayList14.add(((p1f) it4.next()).a);
                }
                arrayList15 = new ArrayList(rl2.t0(list6, 10));
                it5 = list6.iterator();
                while (it5.hasNext()) {
                    arrayList15.add(((o0f) it5.next()).a);
                }
                ArrayList arrayListF5 = ql2.f1(arrayList14, arrayList15);
                arrayList16 = new ArrayList(rl2.t0(list5, 10));
                it6 = list5.iterator();
                while (it6.hasNext()) {
                    arrayList16.add(((p1f) it6.next()).a);
                }
                listY1 = ql2.y1(ql2.C1(ql2.f1(arrayListF5, arrayList16)));
                if (listY1.isEmpty()) {
                    z4 = true;
                } else {
                    p4gVar = vf7Var.l;
                    if (p4gVar != null) {
                        z4 = true;
                        if (!p4gVar.c()) {
                        }
                    } else {
                        z4 = true;
                    }
                    yecVar.p(listY1);
                }
                i53.A(e9e.r(yecVar), null, null, new ek6(yecVar, uccVar2.d, z4, (ja3) null), 3);
                return woiVar2;
                Map map6 = (Map) objA2;
                List list8 = uccVar4.a;
                ArrayList arrayList52 = new ArrayList(rl2.t0(list8, 10));
                Iterator it19 = list8.iterator();
                while (it19.hasNext()) {
                    arrayList52.add(((p1f) it19.next()).a);
                }
                List list9 = uccVar4.b;
                ArrayList arrayList53 = new ArrayList(rl2.t0(list9, 10));
                Iterator it20 = list9.iterator();
                while (it20.hasNext()) {
                    arrayList53.add(((o0f) it20.next()).a);
                }
                ArrayList arrayListF6 = ql2.f1(arrayList52, arrayList53);
                List list10 = uccVar4.c;
                ArrayList arrayList54 = new ArrayList(rl2.t0(list10, 10));
                Iterator it21 = list10.iterator();
                while (it21.hasNext()) {
                    arrayList54.add(((p1f) it21.next()).a);
                }
                ArrayList arrayListF7 = ql2.f1(arrayListF6, arrayList54);
                boolean z12 = uccVar4.d;
                fdcVar.v = uccVar4;
                fdcVar.w = map6;
                fdcVar.z = 2;
                Serializable serializableA2 = z6cVar.a(arrayListF7, z12, fdcVar);
                if (serializableA2 != jc3Var) {
                    ucc uccVar5 = uccVar4;
                    map = map6;
                    objA2 = serializableA2;
                    uccVar2 = uccVar5;
                    map2 = (Map) objA2;
                    List list11 = uccVar2.a;
                    v30Var = uccVar2.h;
                    List list12 = uccVar2.c;
                    z = uccVar2.e;
                    List list13 = uccVar2.b;
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    it = list11.iterator();
                    while (it.hasNext()) {
                        Iterator it110 = it;
                        next = it110.next();
                        boolean z13 = z;
                        if (map.get(((p1f) next).a) != null) {
                            arrayList.add(next);
                        } else {
                            arrayList2.add(next);
                        }
                        it = it110;
                        z = z13;
                    }
                    z2 = z;
                    arrayList3 = new ArrayList();
                    arrayList4 = new ArrayList();
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                        int i210 = size;
                        obj7 = arrayList2.get(i);
                        int i35 = i + 1;
                        if (map2.get(((p1f) obj7).a) != null) {
                            arrayList3.add(obj7);
                        } else {
                            arrayList4.add(obj7);
                        }
                        size = i210;
                        i = i35;
                    }
                    arrayListF1 = ql2.f1(arrayList, arrayList4);
                    arrayList5 = new ArrayList(rl2.t0(arrayListF1, 10));
                    size2 = arrayListF1.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj110 = arrayListF1.get(i2);
                        i2++;
                        p1f p1fVar2 = (p1f) obj110;
                        arrayList5.add(vbb.g1(p1fVar2, (lv4) map.get(p1fVar2.a), map2, v30Var));
                        arrayListF1 = arrayListF1;
                    }
                    hashSet = new HashSet();
                    arrayList6 = new ArrayList();
                    size3 = arrayList5.size();
                    i3 = 0;
                    while (i3 < size3) {
                        obj6 = arrayList5.get(i3);
                        i3++;
                        ArrayList arrayList410 = arrayList5;
                        if (hashSet.add(((l1f) obj6).a)) {
                            arrayList6.add(obj6);
                        }
                        arrayList5 = arrayList410;
                    }
                    arrayList7 = new ArrayList(rl2.t0(arrayList6, 10));
                    size4 = arrayList6.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj111 = arrayList6.get(i4);
                        i4++;
                        arrayList7.add(((l1f) obj111).a);
                    }
                    setD1 = ql2.D1(arrayList7);
                    arrayList8 = new ArrayList(rl2.t0(list13, 10));
                    it2 = list13.iterator();
                    while (it2.hasNext()) {
                        arrayList8.add(vbb.d1((o0f) it2.next(), map2, v30Var));
                    }
                    hashSet2 = new HashSet();
                    arrayList9 = new ArrayList();
                    size5 = arrayList8.size();
                    i5 = 0;
                    while (i5 < size5) {
                        int i36 = size5;
                        obj5 = arrayList8.get(i5);
                        int i37 = i5 + 1;
                        if (hashSet2.add(((m0f) obj5).a)) {
                            arrayList9.add(obj5);
                        }
                        size5 = i36;
                        i5 = i37;
                    }
                    if (z2) {
                        arrayList21 = new ArrayList();
                        size12 = arrayList9.size();
                        i13 = 0;
                        while (i13 < size12) {
                            obj4 = arrayList9.get(i13);
                            i13++;
                            int i38 = size12;
                            if (!setD1.contains(((m0f) obj4).a)) {
                                arrayList21.add(obj4);
                            }
                            size12 = i38;
                        }
                        arrayList9 = arrayList21;
                    }
                    arrayList10 = new ArrayList(rl2.t0(list12, 10));
                    it3 = list12.iterator();
                    while (it3.hasNext()) {
                        arrayList10.add(vbb.f1((p1f) it3.next(), map2, v30Var, false));
                    }
                    if (uccVar2.f == v4cVar3) {
                        arrayList19 = new ArrayList(rl2.t0(arrayList10, 10));
                        size9 = arrayList10.size();
                        i10 = 0;
                        while (i10 < size9) {
                            Object obj112 = arrayList10.get(i10);
                            i10++;
                            arrayList19.add(((m0f) obj112).a);
                        }
                        setD2 = ql2.D1(arrayList19);
                        arrayList20 = new ArrayList();
                        size10 = arrayList3.size();
                        i11 = 0;
                        while (i11 < size10) {
                            obj3 = arrayList3.get(i11);
                            i11++;
                            ArrayList arrayList55 = arrayList3;
                            if (!setD2.contains(((p1f) obj3).a)) {
                                arrayList20.add(obj3);
                            }
                            arrayList3 = arrayList55;
                        }
                        arrayList11 = new ArrayList(rl2.t0(arrayList20, 10));
                        size11 = arrayList20.size();
                        i12 = 0;
                        while (i12 < size11) {
                            Object obj113 = arrayList20.get(i12);
                            i12++;
                            arrayList11.add(vbb.f1((p1f) obj113, map2, v30Var, true));
                        }
                    } else {
                        arrayList11 = mp4Var;
                    }
                    arrayListF2 = ql2.f1(arrayList10, arrayList11);
                    if (uccVar2.g) {
                        arrayList18 = new ArrayList();
                        size8 = arrayListF2.size();
                        i9 = 0;
                        while (i9 < size8) {
                            obj2 = arrayListF2.get(i9);
                            i9++;
                            if (!((m0f) obj2).z) {
                                arrayList18.add(obj2);
                            }
                        }
                        arrayListF2 = arrayList18;
                    }
                    hashSet3 = new HashSet();
                    arrayList12 = new ArrayList();
                    size6 = arrayListF2.size();
                    i6 = 0;
                    while (i6 < size6) {
                        obj = arrayListF2.get(i6);
                        i6++;
                        if (hashSet3.add(((m0f) obj).a)) {
                            arrayList12.add(obj);
                        }
                    }
                    if (hhiVar.i()) {
                        arrayList13 = arrayList6;
                    } else {
                        mx6Var = ((lcc) n5gVar.getValue()).j;
                        if (mx6Var != null) {
                            arrayList17 = new ArrayList();
                            while (r0.hasNext()) {
                                obaVar2 = l1fVar.i;
                                if (obaVar2 == null) {
                                    k3bVar = null;
                                } else {
                                    k3bVar = new k3b(lra.n(obaVar2.a, obaVar2.b, l1fVar.a, "-", "-"), obaVar2.c);
                                }
                                if (k3bVar != null) {
                                    arrayList17.add(k3bVar);
                                }
                            }
                            mapB0 = jk8.b0(arrayList17);
                        } else {
                            mapB0 = np4Var;
                        }
                        if (mapB0.isEmpty()) {
                            arrayList13 = new ArrayList(rl2.t0(arrayList6, 10));
                            size7 = arrayList6.size();
                            i7 = 0;
                            while (i7 < size7) {
                                Object obj114 = arrayList6.get(i7);
                                i7++;
                                l1fVarJ = (l1f) obj114;
                                obaVar = l1fVarJ.i;
                                if (obaVar == null) {
                                    i8 = size7;
                                } else {
                                    i8 = size7;
                                    str = (String) mapB0.get(lra.n(obaVar.a, obaVar.b, l1fVarJ.a, "-", "-"));
                                    if (str != null) {
                                        l1fVarJ = l1f.j(l1fVarJ, null, null, null, oba.a(obaVar, str), null, null, null, null, false, 134217471);
                                    }
                                }
                                arrayList13.add(l1fVarJ);
                                size7 = i8;
                            }
                        } else {
                            arrayList13 = arrayList6;
                        }
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    do {
                        value = n5gVar.getValue();
                        lccVar = (lcc) value;
                        v2VarK0 = ayc.k0(arrayList13);
                        v2VarK1 = ayc.k0(arrayList9);
                        v2VarK2 = ayc.k0(arrayList12);
                        v2VarK3 = lccVar.k;
                        if (v2VarK3 == null) {
                            v2VarK3 = ayc.k0(mp4Var);
                        }
                    } while (!n5gVar.i(value, lcc.b(lccVar, false, null, null, null, null, null, false, z3, null, v2VarK0, v2VarK3, v2VarK1, v2VarK2, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -7809, -1, -1, -1, 7)));
                    yecVar3.h();
                    if (hhiVar.i()) {
                        yecVar = yecVar3;
                    } else {
                        yecVar = yecVar3;
                    }
                    List list14 = uccVar2.a;
                    arrayList14 = new ArrayList(rl2.t0(list14, 10));
                    it4 = list14.iterator();
                    while (it4.hasNext()) {
                        arrayList14.add(((p1f) it4.next()).a);
                    }
                    arrayList15 = new ArrayList(rl2.t0(list13, 10));
                    it5 = list13.iterator();
                    while (it5.hasNext()) {
                        arrayList15.add(((o0f) it5.next()).a);
                    }
                    ArrayList arrayListF8 = ql2.f1(arrayList14, arrayList15);
                    arrayList16 = new ArrayList(rl2.t0(list12, 10));
                    it6 = list12.iterator();
                    while (it6.hasNext()) {
                        arrayList16.add(((p1f) it6.next()).a);
                    }
                    listY1 = ql2.y1(ql2.C1(ql2.f1(arrayListF8, arrayList16)));
                    if (listY1.isEmpty()) {
                        p4gVar = vf7Var.l;
                        if (p4gVar != null) {
                            z4 = true;
                            if (!p4gVar.c()) {
                            }
                        } else {
                            z4 = true;
                        }
                        yecVar.p(listY1);
                    } else {
                        z4 = true;
                    }
                    i53.A(e9e.r(yecVar), null, null, new ek6(yecVar, uccVar2.d, z4, (ja3) null), 3);
                    return woiVar2;
                }
                return jc3Var;
            default:
                vf7 vf7Var2 = yecVar3.a0;
                n5g n5gVar2 = yecVar3.R;
                hhi hhiVar2 = yecVar3.p;
                z6c z6cVar2 = yecVar3.c;
                if (ja3Var instanceof cec) {
                    cecVar = (cec) ja3Var;
                    woiVar = woiVar2;
                    int i39 = cecVar.B;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        cecVar.B = i39 - Integer.MIN_VALUE;
                    }
                    objA = cecVar.z;
                    i14 = cecVar.B;
                    if (i14 != 0) {
                        d26.N(objA);
                        v4cVar = uccVar4.f;
                        z5 = uccVar4.g;
                        List list15 = uccVar4.a;
                        arrayList22 = new ArrayList(rl2.t0(list15, 10));
                        it7 = list15.iterator();
                        while (it7.hasNext()) {
                            arrayList22.add(((p1f) it7.next()).a);
                        }
                        boolean z14 = uccVar4.d;
                        cecVar.v = uccVar4;
                        cecVar.w = v4cVar;
                        cecVar.y = z5;
                        cecVar.B = 1;
                        objA = z6cVar2.g.a(z6cVar2.d, arrayList22, z14, v4cVar, cecVar);
                        if (objA != jc3Var) {
                            v4cVar2 = v4cVar;
                        }
                        return jc3Var;
                    }
                    if (i14 != 1) {
                        boolean z15 = cecVar.y;
                        v4c v4cVar5 = cecVar.w;
                        ucc uccVar6 = cecVar.v;
                        d26.N(objA);
                        z5 = z15;
                        uccVar4 = uccVar6;
                        v4cVar2 = v4cVar5;
                    } else {
                        if (i14 == 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z6 = cecVar.y;
                        map4 = cecVar.x;
                        v4cVar2 = cecVar.w;
                        ucc uccVar7 = cecVar.v;
                        d26.N(objA);
                        np4Var = np4Var;
                        uccVar3 = uccVar7;
                        hhiVar2 = hhiVar2;
                    }
                    map5 = (Map) objA;
                    List list16 = uccVar3.a;
                    v30Var2 = uccVar3.h;
                    list = uccVar3.c;
                    z7 = uccVar3.e;
                    list2 = uccVar3.b;
                    arrayList26 = new ArrayList();
                    arrayList27 = new ArrayList();
                    it11 = list16.iterator();
                    while (true) {
                        z8 = z6;
                        if (it11.hasNext()) {
                            arrayList28 = new ArrayList();
                            arrayList29 = new ArrayList();
                            size13 = arrayList27.size();
                            ucc uccVar8 = uccVar3;
                            i15 = 0;
                            while (i15 < size13) {
                                int i40 = size13;
                                obj14 = arrayList27.get(i15);
                                int i41 = i15 + 1;
                                if (map5.get(((p1f) obj14).a) != null) {
                                    arrayList28.add(obj14);
                                } else {
                                    arrayList29.add(obj14);
                                }
                                size13 = i40;
                                i15 = i41;
                            }
                            arrayListF3 = ql2.f1(arrayList26, arrayList29);
                            arrayList30 = new ArrayList(rl2.t0(arrayListF3, 10));
                            size14 = arrayListF3.size();
                            i16 = 0;
                            while (i16 < size14) {
                                Object obj21 = arrayListF3.get(i16);
                                i16++;
                                p1f p1fVar3 = (p1f) obj21;
                                arrayList30.add(vbb.g1(p1fVar3, (lv4) map4.get(p1fVar3.a), map5, v30Var2));
                                arrayListF3 = arrayListF3;
                            }
                            hashSet4 = new HashSet();
                            arrayList31 = new ArrayList();
                            size15 = arrayList30.size();
                            i17 = 0;
                            while (i17 < size15) {
                                obj13 = arrayList30.get(i17);
                                i17++;
                                ArrayList arrayList56 = arrayList30;
                                if (hashSet4.add(((l1f) obj13).a)) {
                                    arrayList31.add(obj13);
                                }
                                arrayList30 = arrayList56;
                            }
                            arrayList32 = new ArrayList(rl2.t0(arrayList31, 10));
                            size16 = arrayList31.size();
                            i18 = 0;
                            while (i18 < size16) {
                                Object obj22 = arrayList31.get(i18);
                                i18++;
                                arrayList32.add(((l1f) obj22).a);
                            }
                            setD3 = ql2.D1(arrayList32);
                            arrayList33 = new ArrayList(rl2.t0(list2, 10));
                            it12 = list2.iterator();
                            while (it12.hasNext()) {
                                arrayList33.add(vbb.d1((o0f) it12.next(), map5, v30Var2));
                            }
                            hashSet5 = new HashSet();
                            arrayList34 = new ArrayList();
                            size17 = arrayList33.size();
                            i19 = 0;
                            while (i19 < size17) {
                                int i42 = size17;
                                obj12 = arrayList33.get(i19);
                                i19++;
                                ArrayList arrayList57 = arrayList33;
                                if (hashSet5.add(((m0f) obj12).a)) {
                                    arrayList34.add(obj12);
                                }
                                size17 = i42;
                                arrayList33 = arrayList57;
                            }
                            if (z7) {
                                arrayList47 = new ArrayList();
                                size24 = arrayList34.size();
                                i26 = 0;
                                while (i26 < size24) {
                                    obj11 = arrayList34.get(i26);
                                    i26++;
                                    int i43 = size24;
                                    if (!setD3.contains(((m0f) obj11).a)) {
                                        arrayList47.add(obj11);
                                    }
                                    size24 = i43;
                                }
                                arrayList34 = arrayList47;
                            }
                            arrayList35 = new ArrayList(rl2.t0(list, 10));
                            it13 = list.iterator();
                            while (it13.hasNext()) {
                                arrayList35.add(vbb.f1((p1f) it13.next(), map5, v30Var2, false));
                            }
                            if (v4cVar2 == v4cVar3) {
                                arrayList45 = new ArrayList(rl2.t0(arrayList35, 10));
                                size21 = arrayList35.size();
                                i23 = 0;
                                while (i23 < size21) {
                                    Object obj23 = arrayList35.get(i23);
                                    i23++;
                                    arrayList45.add(((m0f) obj23).a);
                                }
                                setD4 = ql2.D1(arrayList45);
                                arrayList46 = new ArrayList();
                                size22 = arrayList28.size();
                                i24 = 0;
                                while (i24 < size22) {
                                    obj10 = arrayList28.get(i24);
                                    i24++;
                                    if (!setD4.contains(((p1f) obj10).a)) {
                                        arrayList46.add(obj10);
                                    }
                                }
                                arrayList36 = new ArrayList(rl2.t0(arrayList46, 10));
                                size23 = arrayList46.size();
                                i25 = 0;
                                while (i25 < size23) {
                                    Object obj24 = arrayList46.get(i25);
                                    i25++;
                                    arrayList36.add(vbb.f1((p1f) obj24, map5, v30Var2, true));
                                }
                            } else {
                                arrayList36 = mp4Var;
                            }
                            arrayListF4 = ql2.f1(arrayList35, arrayList36);
                            if (z8) {
                                arrayList44 = new ArrayList();
                                size20 = arrayListF4.size();
                                i22 = 0;
                                while (i22 < size20) {
                                    obj9 = arrayListF4.get(i22);
                                    i22++;
                                    if (!((m0f) obj9).z) {
                                        arrayList44.add(obj9);
                                    }
                                }
                                arrayListF4 = arrayList44;
                            }
                            hashSet6 = new HashSet();
                            arrayList37 = new ArrayList();
                            size18 = arrayListF4.size();
                            i20 = 0;
                            while (i20 < size18) {
                                obj8 = arrayListF4.get(i20);
                                i20++;
                                if (hashSet6.add(((m0f) obj8).a)) {
                                    arrayList37.add(obj8);
                                }
                            }
                            if (hhiVar2.i()) {
                                mx6Var2 = ((lcc) n5gVar2.getValue()).d;
                                if (mx6Var2 != null) {
                                    arrayList43 = new ArrayList();
                                    for (l1f l1fVar3 : mx6Var2) {
                                        obaVar4 = l1fVar3.i;
                                        if (obaVar4 == null) {
                                            k3bVar2 = null;
                                        } else {
                                            k3bVar2 = new k3b(lra.n(obaVar4.a, obaVar4.b, l1fVar3.a, "-", "-"), obaVar4.c);
                                        }
                                        if (k3bVar2 != null) {
                                            arrayList43.add(k3bVar2);
                                        }
                                    }
                                    mapB1 = jk8.b0(arrayList43);
                                } else {
                                    mapB1 = np4Var;
                                }
                                if (mapB1.isEmpty()) {
                                    arrayList38 = arrayList31;
                                } else {
                                    arrayList42 = new ArrayList(rl2.t0(arrayList31, 10));
                                    size19 = arrayList31.size();
                                    i21 = 0;
                                    while (i21 < size19) {
                                        Object obj25 = arrayList31.get(i21);
                                        i21++;
                                        l1fVarJ2 = (l1f) obj25;
                                        obaVar3 = l1fVarJ2.i;
                                        if (obaVar3 != null) {
                                            str2 = (String) mapB1.get(lra.n(obaVar3.a, obaVar3.b, l1fVarJ2.a, "-", "-"));
                                            if (str2 != null) {
                                                l1fVarJ2 = l1f.j(l1fVarJ2, null, null, null, oba.a(obaVar3, str2), null, null, null, null, false, 134217471);
                                            }
                                        }
                                        arrayList42.add(l1fVarJ2);
                                    }
                                    arrayList38 = arrayList42;
                                }
                            } else {
                                arrayList38 = arrayList31;
                            }
                            if (z7 || list2.isEmpty() || !arrayList34.isEmpty()) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            do {
                                value2 = n5gVar2.getValue();
                                lccVar2 = (lcc) value2;
                                v2VarK4 = ayc.k0(arrayList38);
                                v2VarK5 = ayc.k0(arrayList34);
                                v2VarK6 = ayc.k0(arrayList37);
                                mx6VarK0 = lccVar2.e;
                                if (mx6VarK0 == null) {
                                    mx6VarK0 = ayc.k0(mp4Var);
                                }
                            } while (!n5gVar2.i(value2, lcc.b(lccVar2, false, null, null, v2VarK4, mx6VarK0, v2VarK5, z9, false, v2VarK6, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -377, -1, -1, -1, 7)));
                            yecVar3.h();
                            if (hhiVar2.i() || ((p4gVar4 = vf7Var2.m) != null && p4gVar4.c())) {
                                yecVar2 = yecVar3;
                            } else {
                                ArrayList arrayList58 = new ArrayList();
                                int size26 = arrayList31.size();
                                int i44 = 0;
                                while (i44 < size26) {
                                    Object obj26 = arrayList31.get(i44);
                                    i44++;
                                    l1f l1fVar4 = (l1f) obj26;
                                    if (l1fVar4.i != null && l1fVar4.b != null) {
                                        arrayList58.add(obj26);
                                    }
                                }
                                if (arrayList58.isEmpty()) {
                                    yecVar2 = yecVar3;
                                } else {
                                    yecVar2 = yecVar3;
                                    i53.A(hc3Var, null, null, new ycc(yecVar2, arrayList58, null, (byte) 4), 3);
                                }
                            }
                            List list17 = uccVar8.a;
                            arrayList39 = new ArrayList(rl2.t0(list17, 10));
                            it14 = list17.iterator();
                            while (it14.hasNext()) {
                                arrayList39.add(((p1f) it14.next()).a);
                            }
                            arrayList40 = new ArrayList(rl2.t0(list2, 10));
                            it15 = list2.iterator();
                            while (it15.hasNext()) {
                                arrayList40.add(((o0f) it15.next()).a);
                            }
                            ArrayList arrayListF9 = ql2.f1(arrayList39, arrayList40);
                            arrayList41 = new ArrayList(rl2.t0(list, 10));
                            it16 = list.iterator();
                            while (it16.hasNext()) {
                                arrayList41.add(((p1f) it16.next()).a);
                            }
                            listY2 = ql2.y1(ql2.C1(ql2.f1(arrayListF9, arrayList41)));
                            if (!listY2.isEmpty() && ((p4gVar3 = vf7Var2.l) == null || !p4gVar3.c())) {
                                yecVar2.p(listY2);
                            }
                            i53.A(e9e.r(yecVar2), null, null, new ek6(yecVar2, uccVar8.d, false, (ja3) null), 3);
                            return woiVar;
                        }
                        next2 = it11.next();
                        Iterator it22 = it11;
                        if (map4.get(((p1f) next2).a) != null) {
                            arrayList26.add(next2);
                        } else {
                            arrayList27.add(next2);
                        }
                        z6 = z8;
                        it11 = it22;
                    }
                    map3 = (Map) objA;
                    List list18 = uccVar4.a;
                    arrayList23 = new ArrayList(rl2.t0(list18, 10));
                    it8 = list18.iterator();
                    while (it8.hasNext()) {
                        arrayList23.add(((p1f) it8.next()).a);
                    }
                    List list19 = uccVar4.b;
                    arrayList24 = new ArrayList(rl2.t0(list19, 10));
                    it9 = list19.iterator();
                    while (it9.hasNext()) {
                        arrayList24.add(((o0f) it9.next()).a);
                    }
                    ArrayList arrayListF10 = ql2.f1(arrayList23, arrayList24);
                    List list20 = uccVar4.c;
                    arrayList25 = new ArrayList(rl2.t0(list20, 10));
                    it10 = list20.iterator();
                    while (it10.hasNext()) {
                        arrayList25.add(((p1f) it10.next()).a);
                    }
                    ArrayList arrayListF11 = ql2.f1(arrayListF10, arrayList25);
                    boolean z16 = uccVar4.d;
                    cecVar.v = uccVar4;
                    cecVar.w = v4cVar2;
                    cecVar.x = map3;
                    cecVar.y = z5;
                    cecVar.B = 2;
                    serializableA = z6cVar2.a(arrayListF11, z16, cecVar);
                    if (serializableA != jc3Var) {
                        boolean z17 = z5;
                        map4 = map3;
                        objA = serializableA;
                        uccVar3 = uccVar4;
                        z6 = z17;
                        map5 = (Map) objA;
                        List list110 = uccVar3.a;
                        v30Var2 = uccVar3.h;
                        list = uccVar3.c;
                        z7 = uccVar3.e;
                        list2 = uccVar3.b;
                        arrayList26 = new ArrayList();
                        arrayList27 = new ArrayList();
                        it11 = list110.iterator();
                        while (true) {
                            z8 = z6;
                            if (it11.hasNext()) {
                                arrayList28 = new ArrayList();
                                arrayList29 = new ArrayList();
                                size13 = arrayList27.size();
                                ucc uccVar9 = uccVar3;
                                i15 = 0;
                                while (i15 < size13) {
                                    int i45 = size13;
                                    obj14 = arrayList27.get(i15);
                                    int i46 = i15 + 1;
                                    if (map5.get(((p1f) obj14).a) != null) {
                                        arrayList28.add(obj14);
                                    } else {
                                        arrayList29.add(obj14);
                                    }
                                    size13 = i45;
                                    i15 = i46;
                                }
                                arrayListF3 = ql2.f1(arrayList26, arrayList29);
                                arrayList30 = new ArrayList(rl2.t0(arrayListF3, 10));
                                size14 = arrayListF3.size();
                                i16 = 0;
                                while (i16 < size14) {
                                    Object obj27 = arrayListF3.get(i16);
                                    i16++;
                                    p1f p1fVar4 = (p1f) obj27;
                                    arrayList30.add(vbb.g1(p1fVar4, (lv4) map4.get(p1fVar4.a), map5, v30Var2));
                                    arrayListF3 = arrayListF3;
                                }
                                hashSet4 = new HashSet();
                                arrayList31 = new ArrayList();
                                size15 = arrayList30.size();
                                i17 = 0;
                                while (i17 < size15) {
                                    obj13 = arrayList30.get(i17);
                                    i17++;
                                    ArrayList arrayList59 = arrayList30;
                                    if (hashSet4.add(((l1f) obj13).a)) {
                                        arrayList31.add(obj13);
                                    }
                                    arrayList30 = arrayList59;
                                }
                                arrayList32 = new ArrayList(rl2.t0(arrayList31, 10));
                                size16 = arrayList31.size();
                                i18 = 0;
                                while (i18 < size16) {
                                    Object obj28 = arrayList31.get(i18);
                                    i18++;
                                    arrayList32.add(((l1f) obj28).a);
                                }
                                setD3 = ql2.D1(arrayList32);
                                arrayList33 = new ArrayList(rl2.t0(list2, 10));
                                it12 = list2.iterator();
                                while (it12.hasNext()) {
                                    arrayList33.add(vbb.d1((o0f) it12.next(), map5, v30Var2));
                                }
                                hashSet5 = new HashSet();
                                arrayList34 = new ArrayList();
                                size17 = arrayList33.size();
                                i19 = 0;
                                while (i19 < size17) {
                                    int i47 = size17;
                                    obj12 = arrayList33.get(i19);
                                    i19++;
                                    ArrayList arrayList510 = arrayList33;
                                    if (hashSet5.add(((m0f) obj12).a)) {
                                        arrayList34.add(obj12);
                                    }
                                    size17 = i47;
                                    arrayList33 = arrayList510;
                                }
                                if (z7) {
                                    arrayList47 = new ArrayList();
                                    size24 = arrayList34.size();
                                    i26 = 0;
                                    while (i26 < size24) {
                                        obj11 = arrayList34.get(i26);
                                        i26++;
                                        int i48 = size24;
                                        if (!setD3.contains(((m0f) obj11).a)) {
                                            arrayList47.add(obj11);
                                        }
                                        size24 = i48;
                                    }
                                    arrayList34 = arrayList47;
                                }
                                arrayList35 = new ArrayList(rl2.t0(list, 10));
                                it13 = list.iterator();
                                while (it13.hasNext()) {
                                    arrayList35.add(vbb.f1((p1f) it13.next(), map5, v30Var2, false));
                                }
                                if (v4cVar2 == v4cVar3) {
                                    arrayList45 = new ArrayList(rl2.t0(arrayList35, 10));
                                    size21 = arrayList35.size();
                                    i23 = 0;
                                    while (i23 < size21) {
                                        Object obj29 = arrayList35.get(i23);
                                        i23++;
                                        arrayList45.add(((m0f) obj29).a);
                                    }
                                    setD4 = ql2.D1(arrayList45);
                                    arrayList46 = new ArrayList();
                                    size22 = arrayList28.size();
                                    i24 = 0;
                                    while (i24 < size22) {
                                        obj10 = arrayList28.get(i24);
                                        i24++;
                                        if (!setD4.contains(((p1f) obj10).a)) {
                                            arrayList46.add(obj10);
                                        }
                                    }
                                    arrayList36 = new ArrayList(rl2.t0(arrayList46, 10));
                                    size23 = arrayList46.size();
                                    i25 = 0;
                                    while (i25 < size23) {
                                        Object obj210 = arrayList46.get(i25);
                                        i25++;
                                        arrayList36.add(vbb.f1((p1f) obj210, map5, v30Var2, true));
                                    }
                                } else {
                                    arrayList36 = mp4Var;
                                }
                                arrayListF4 = ql2.f1(arrayList35, arrayList36);
                                if (z8) {
                                    arrayList44 = new ArrayList();
                                    size20 = arrayListF4.size();
                                    i22 = 0;
                                    while (i22 < size20) {
                                        obj9 = arrayListF4.get(i22);
                                        i22++;
                                        if (!((m0f) obj9).z) {
                                            arrayList44.add(obj9);
                                        }
                                    }
                                    arrayListF4 = arrayList44;
                                }
                                hashSet6 = new HashSet();
                                arrayList37 = new ArrayList();
                                size18 = arrayListF4.size();
                                i20 = 0;
                                while (i20 < size18) {
                                    obj8 = arrayListF4.get(i20);
                                    i20++;
                                    if (hashSet6.add(((m0f) obj8).a)) {
                                        arrayList37.add(obj8);
                                    }
                                }
                                if (hhiVar2.i()) {
                                    arrayList38 = arrayList31;
                                } else {
                                    mx6Var2 = ((lcc) n5gVar2.getValue()).d;
                                    if (mx6Var2 != null) {
                                        arrayList43 = new ArrayList();
                                        while (r0.hasNext()) {
                                            obaVar4 = l1fVar3.i;
                                            if (obaVar4 == null) {
                                                k3bVar2 = null;
                                            } else {
                                                k3bVar2 = new k3b(lra.n(obaVar4.a, obaVar4.b, l1fVar3.a, "-", "-"), obaVar4.c);
                                            }
                                            if (k3bVar2 != null) {
                                                arrayList43.add(k3bVar2);
                                            }
                                        }
                                        mapB1 = jk8.b0(arrayList43);
                                    } else {
                                        mapB1 = np4Var;
                                    }
                                    if (mapB1.isEmpty()) {
                                        arrayList42 = new ArrayList(rl2.t0(arrayList31, 10));
                                        size19 = arrayList31.size();
                                        i21 = 0;
                                        while (i21 < size19) {
                                            Object obj211 = arrayList31.get(i21);
                                            i21++;
                                            l1fVarJ2 = (l1f) obj211;
                                            obaVar3 = l1fVarJ2.i;
                                            if (obaVar3 != null) {
                                                str2 = (String) mapB1.get(lra.n(obaVar3.a, obaVar3.b, l1fVarJ2.a, "-", "-"));
                                                if (str2 != null) {
                                                    l1fVarJ2 = l1f.j(l1fVarJ2, null, null, null, oba.a(obaVar3, str2), null, null, null, null, false, 134217471);
                                                }
                                            }
                                            arrayList42.add(l1fVarJ2);
                                        }
                                        arrayList38 = arrayList42;
                                    } else {
                                        arrayList38 = arrayList31;
                                    }
                                }
                                if (z7) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                do {
                                    value2 = n5gVar2.getValue();
                                    lccVar2 = (lcc) value2;
                                    v2VarK4 = ayc.k0(arrayList38);
                                    v2VarK5 = ayc.k0(arrayList34);
                                    v2VarK6 = ayc.k0(arrayList37);
                                    mx6VarK0 = lccVar2.e;
                                    if (mx6VarK0 == null) {
                                        mx6VarK0 = ayc.k0(mp4Var);
                                    }
                                } while (!n5gVar2.i(value2, lcc.b(lccVar2, false, null, null, v2VarK4, mx6VarK0, v2VarK5, z9, false, v2VarK6, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -377, -1, -1, -1, 7)));
                                yecVar3.h();
                                if (hhiVar2.i()) {
                                    yecVar2 = yecVar3;
                                } else {
                                    yecVar2 = yecVar3;
                                }
                                List list111 = uccVar9.a;
                                arrayList39 = new ArrayList(rl2.t0(list111, 10));
                                it14 = list111.iterator();
                                while (it14.hasNext()) {
                                    arrayList39.add(((p1f) it14.next()).a);
                                }
                                arrayList40 = new ArrayList(rl2.t0(list2, 10));
                                it15 = list2.iterator();
                                while (it15.hasNext()) {
                                    arrayList40.add(((o0f) it15.next()).a);
                                }
                                ArrayList arrayListF12 = ql2.f1(arrayList39, arrayList40);
                                arrayList41 = new ArrayList(rl2.t0(list, 10));
                                it16 = list.iterator();
                                while (it16.hasNext()) {
                                    arrayList41.add(((p1f) it16.next()).a);
                                }
                                listY2 = ql2.y1(ql2.C1(ql2.f1(arrayListF12, arrayList41)));
                                if (!listY2.isEmpty()) {
                                    yecVar2.p(listY2);
                                }
                                i53.A(e9e.r(yecVar2), null, null, new ek6(yecVar2, uccVar9.d, false, (ja3) null), 3);
                                return woiVar;
                            }
                            next2 = it11.next();
                            Iterator it23 = it11;
                            if (map4.get(((p1f) next2).a) != null) {
                                arrayList26.add(next2);
                            } else {
                                arrayList27.add(next2);
                            }
                            z6 = z8;
                            it11 = it23;
                        }
                    }
                    return jc3Var;
                }
                woiVar = woiVar2;
                cecVar = new cec(this, ja3Var);
                objA = cecVar.z;
                i14 = cecVar.B;
                if (i14 != 0) {
                    d26.N(objA);
                    v4cVar = uccVar4.f;
                    z5 = uccVar4.g;
                    List list112 = uccVar4.a;
                    arrayList22 = new ArrayList(rl2.t0(list112, 10));
                    it7 = list112.iterator();
                    while (it7.hasNext()) {
                        arrayList22.add(((p1f) it7.next()).a);
                    }
                    boolean z18 = uccVar4.d;
                    cecVar.v = uccVar4;
                    cecVar.w = v4cVar;
                    cecVar.y = z5;
                    cecVar.B = 1;
                    objA = z6cVar2.g.a(z6cVar2.d, arrayList22, z18, v4cVar, cecVar);
                    if (objA != jc3Var) {
                        v4cVar2 = v4cVar;
                    }
                    return jc3Var;
                }
                if (i14 != 1) {
                    boolean z19 = cecVar.y;
                    v4c v4cVar6 = cecVar.w;
                    ucc uccVar10 = cecVar.v;
                    d26.N(objA);
                    z5 = z19;
                    uccVar4 = uccVar10;
                    v4cVar2 = v4cVar6;
                } else {
                    if (i14 == 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z6 = cecVar.y;
                    map4 = cecVar.x;
                    v4cVar2 = cecVar.w;
                    ucc uccVar11 = cecVar.v;
                    d26.N(objA);
                    np4Var = np4Var;
                    uccVar3 = uccVar11;
                    hhiVar2 = hhiVar2;
                }
                map5 = (Map) objA;
                List list113 = uccVar3.a;
                v30Var2 = uccVar3.h;
                list = uccVar3.c;
                z7 = uccVar3.e;
                list2 = uccVar3.b;
                arrayList26 = new ArrayList();
                arrayList27 = new ArrayList();
                it11 = list113.iterator();
                while (true) {
                    z8 = z6;
                    if (it11.hasNext()) {
                        arrayList28 = new ArrayList();
                        arrayList29 = new ArrayList();
                        size13 = arrayList27.size();
                        ucc uccVar12 = uccVar3;
                        i15 = 0;
                        while (i15 < size13) {
                            int i49 = size13;
                            obj14 = arrayList27.get(i15);
                            int i410 = i15 + 1;
                            if (map5.get(((p1f) obj14).a) != null) {
                                arrayList28.add(obj14);
                            } else {
                                arrayList29.add(obj14);
                            }
                            size13 = i49;
                            i15 = i410;
                        }
                        arrayListF3 = ql2.f1(arrayList26, arrayList29);
                        arrayList30 = new ArrayList(rl2.t0(arrayListF3, 10));
                        size14 = arrayListF3.size();
                        i16 = 0;
                        while (i16 < size14) {
                            Object obj212 = arrayListF3.get(i16);
                            i16++;
                            p1f p1fVar5 = (p1f) obj212;
                            arrayList30.add(vbb.g1(p1fVar5, (lv4) map4.get(p1fVar5.a), map5, v30Var2));
                            arrayListF3 = arrayListF3;
                        }
                        hashSet4 = new HashSet();
                        arrayList31 = new ArrayList();
                        size15 = arrayList30.size();
                        i17 = 0;
                        while (i17 < size15) {
                            obj13 = arrayList30.get(i17);
                            i17++;
                            ArrayList arrayList511 = arrayList30;
                            if (hashSet4.add(((l1f) obj13).a)) {
                                arrayList31.add(obj13);
                            }
                            arrayList30 = arrayList511;
                        }
                        arrayList32 = new ArrayList(rl2.t0(arrayList31, 10));
                        size16 = arrayList31.size();
                        i18 = 0;
                        while (i18 < size16) {
                            Object obj213 = arrayList31.get(i18);
                            i18++;
                            arrayList32.add(((l1f) obj213).a);
                        }
                        setD3 = ql2.D1(arrayList32);
                        arrayList33 = new ArrayList(rl2.t0(list2, 10));
                        it12 = list2.iterator();
                        while (it12.hasNext()) {
                            arrayList33.add(vbb.d1((o0f) it12.next(), map5, v30Var2));
                        }
                        hashSet5 = new HashSet();
                        arrayList34 = new ArrayList();
                        size17 = arrayList33.size();
                        i19 = 0;
                        while (i19 < size17) {
                            int i411 = size17;
                            obj12 = arrayList33.get(i19);
                            i19++;
                            ArrayList arrayList512 = arrayList33;
                            if (hashSet5.add(((m0f) obj12).a)) {
                                arrayList34.add(obj12);
                            }
                            size17 = i411;
                            arrayList33 = arrayList512;
                        }
                        if (z7) {
                            arrayList47 = new ArrayList();
                            size24 = arrayList34.size();
                            i26 = 0;
                            while (i26 < size24) {
                                obj11 = arrayList34.get(i26);
                                i26++;
                                int i412 = size24;
                                if (!setD3.contains(((m0f) obj11).a)) {
                                    arrayList47.add(obj11);
                                }
                                size24 = i412;
                            }
                            arrayList34 = arrayList47;
                        }
                        arrayList35 = new ArrayList(rl2.t0(list, 10));
                        it13 = list.iterator();
                        while (it13.hasNext()) {
                            arrayList35.add(vbb.f1((p1f) it13.next(), map5, v30Var2, false));
                        }
                        if (v4cVar2 == v4cVar3) {
                            arrayList45 = new ArrayList(rl2.t0(arrayList35, 10));
                            size21 = arrayList35.size();
                            i23 = 0;
                            while (i23 < size21) {
                                Object obj214 = arrayList35.get(i23);
                                i23++;
                                arrayList45.add(((m0f) obj214).a);
                            }
                            setD4 = ql2.D1(arrayList45);
                            arrayList46 = new ArrayList();
                            size22 = arrayList28.size();
                            i24 = 0;
                            while (i24 < size22) {
                                obj10 = arrayList28.get(i24);
                                i24++;
                                if (!setD4.contains(((p1f) obj10).a)) {
                                    arrayList46.add(obj10);
                                }
                            }
                            arrayList36 = new ArrayList(rl2.t0(arrayList46, 10));
                            size23 = arrayList46.size();
                            i25 = 0;
                            while (i25 < size23) {
                                Object obj215 = arrayList46.get(i25);
                                i25++;
                                arrayList36.add(vbb.f1((p1f) obj215, map5, v30Var2, true));
                            }
                        } else {
                            arrayList36 = mp4Var;
                        }
                        arrayListF4 = ql2.f1(arrayList35, arrayList36);
                        if (z8) {
                            arrayList44 = new ArrayList();
                            size20 = arrayListF4.size();
                            i22 = 0;
                            while (i22 < size20) {
                                obj9 = arrayListF4.get(i22);
                                i22++;
                                if (!((m0f) obj9).z) {
                                    arrayList44.add(obj9);
                                }
                            }
                            arrayListF4 = arrayList44;
                        }
                        hashSet6 = new HashSet();
                        arrayList37 = new ArrayList();
                        size18 = arrayListF4.size();
                        i20 = 0;
                        while (i20 < size18) {
                            obj8 = arrayListF4.get(i20);
                            i20++;
                            if (hashSet6.add(((m0f) obj8).a)) {
                                arrayList37.add(obj8);
                            }
                        }
                        if (hhiVar2.i()) {
                            arrayList38 = arrayList31;
                        } else {
                            mx6Var2 = ((lcc) n5gVar2.getValue()).d;
                            if (mx6Var2 != null) {
                                arrayList43 = new ArrayList();
                                while (r0.hasNext()) {
                                    obaVar4 = l1fVar3.i;
                                    if (obaVar4 == null) {
                                        k3bVar2 = null;
                                    } else {
                                        k3bVar2 = new k3b(lra.n(obaVar4.a, obaVar4.b, l1fVar3.a, "-", "-"), obaVar4.c);
                                    }
                                    if (k3bVar2 != null) {
                                        arrayList43.add(k3bVar2);
                                    }
                                }
                                mapB1 = jk8.b0(arrayList43);
                            } else {
                                mapB1 = np4Var;
                            }
                            if (mapB1.isEmpty()) {
                                arrayList42 = new ArrayList(rl2.t0(arrayList31, 10));
                                size19 = arrayList31.size();
                                i21 = 0;
                                while (i21 < size19) {
                                    Object obj216 = arrayList31.get(i21);
                                    i21++;
                                    l1fVarJ2 = (l1f) obj216;
                                    obaVar3 = l1fVarJ2.i;
                                    if (obaVar3 != null) {
                                        str2 = (String) mapB1.get(lra.n(obaVar3.a, obaVar3.b, l1fVarJ2.a, "-", "-"));
                                        if (str2 != null) {
                                            l1fVarJ2 = l1f.j(l1fVarJ2, null, null, null, oba.a(obaVar3, str2), null, null, null, null, false, 134217471);
                                        }
                                    }
                                    arrayList42.add(l1fVarJ2);
                                }
                                arrayList38 = arrayList42;
                            } else {
                                arrayList38 = arrayList31;
                            }
                        }
                        if (z7) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        do {
                            value2 = n5gVar2.getValue();
                            lccVar2 = (lcc) value2;
                            v2VarK4 = ayc.k0(arrayList38);
                            v2VarK5 = ayc.k0(arrayList34);
                            v2VarK6 = ayc.k0(arrayList37);
                            mx6VarK0 = lccVar2.e;
                            if (mx6VarK0 == null) {
                                mx6VarK0 = ayc.k0(mp4Var);
                            }
                        } while (!n5gVar2.i(value2, lcc.b(lccVar2, false, null, null, v2VarK4, mx6VarK0, v2VarK5, z9, false, v2VarK6, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -377, -1, -1, -1, 7)));
                        yecVar3.h();
                        if (hhiVar2.i()) {
                            yecVar2 = yecVar3;
                        } else {
                            yecVar2 = yecVar3;
                        }
                        List list114 = uccVar12.a;
                        arrayList39 = new ArrayList(rl2.t0(list114, 10));
                        it14 = list114.iterator();
                        while (it14.hasNext()) {
                            arrayList39.add(((p1f) it14.next()).a);
                        }
                        arrayList40 = new ArrayList(rl2.t0(list2, 10));
                        it15 = list2.iterator();
                        while (it15.hasNext()) {
                            arrayList40.add(((o0f) it15.next()).a);
                        }
                        ArrayList arrayListF13 = ql2.f1(arrayList39, arrayList40);
                        arrayList41 = new ArrayList(rl2.t0(list, 10));
                        it16 = list.iterator();
                        while (it16.hasNext()) {
                            arrayList41.add(((p1f) it16.next()).a);
                        }
                        listY2 = ql2.y1(ql2.C1(ql2.f1(arrayListF13, arrayList41)));
                        if (!listY2.isEmpty()) {
                            yecVar2.p(listY2);
                        }
                        i53.A(e9e.r(yecVar2), null, null, new ek6(yecVar2, uccVar12.d, false, (ja3) null), 3);
                        return woiVar;
                    }
                    next2 = it11.next();
                    Iterator it24 = it11;
                    if (map4.get(((p1f) next2).a) != null) {
                        arrayList26.add(next2);
                    } else {
                        arrayList27.add(next2);
                    }
                    z6 = z8;
                    it11 = it24;
                }
                map3 = (Map) objA;
                List list115 = uccVar4.a;
                arrayList23 = new ArrayList(rl2.t0(list115, 10));
                it8 = list115.iterator();
                while (it8.hasNext()) {
                    arrayList23.add(((p1f) it8.next()).a);
                }
                List list116 = uccVar4.b;
                arrayList24 = new ArrayList(rl2.t0(list116, 10));
                it9 = list116.iterator();
                while (it9.hasNext()) {
                    arrayList24.add(((o0f) it9.next()).a);
                }
                ArrayList arrayListF14 = ql2.f1(arrayList23, arrayList24);
                List list21 = uccVar4.c;
                arrayList25 = new ArrayList(rl2.t0(list21, 10));
                it10 = list21.iterator();
                while (it10.hasNext()) {
                    arrayList25.add(((p1f) it10.next()).a);
                }
                ArrayList arrayListF15 = ql2.f1(arrayListF14, arrayList25);
                boolean z110 = uccVar4.d;
                cecVar.v = uccVar4;
                cecVar.w = v4cVar2;
                cecVar.x = map3;
                cecVar.y = z5;
                cecVar.B = 2;
                serializableA = z6cVar2.a(arrayListF15, z110, cecVar);
                if (serializableA != jc3Var) {
                    boolean z111 = z5;
                    map4 = map3;
                    objA = serializableA;
                    uccVar3 = uccVar4;
                    z6 = z111;
                    map5 = (Map) objA;
                    List list117 = uccVar3.a;
                    v30Var2 = uccVar3.h;
                    list = uccVar3.c;
                    z7 = uccVar3.e;
                    list2 = uccVar3.b;
                    arrayList26 = new ArrayList();
                    arrayList27 = new ArrayList();
                    it11 = list117.iterator();
                    while (true) {
                        z8 = z6;
                        if (it11.hasNext()) {
                            arrayList28 = new ArrayList();
                            arrayList29 = new ArrayList();
                            size13 = arrayList27.size();
                            ucc uccVar13 = uccVar3;
                            i15 = 0;
                            while (i15 < size13) {
                                int i413 = size13;
                                obj14 = arrayList27.get(i15);
                                int i414 = i15 + 1;
                                if (map5.get(((p1f) obj14).a) != null) {
                                    arrayList28.add(obj14);
                                } else {
                                    arrayList29.add(obj14);
                                }
                                size13 = i413;
                                i15 = i414;
                            }
                            arrayListF3 = ql2.f1(arrayList26, arrayList29);
                            arrayList30 = new ArrayList(rl2.t0(arrayListF3, 10));
                            size14 = arrayListF3.size();
                            i16 = 0;
                            while (i16 < size14) {
                                Object obj217 = arrayListF3.get(i16);
                                i16++;
                                p1f p1fVar6 = (p1f) obj217;
                                arrayList30.add(vbb.g1(p1fVar6, (lv4) map4.get(p1fVar6.a), map5, v30Var2));
                                arrayListF3 = arrayListF3;
                            }
                            hashSet4 = new HashSet();
                            arrayList31 = new ArrayList();
                            size15 = arrayList30.size();
                            i17 = 0;
                            while (i17 < size15) {
                                obj13 = arrayList30.get(i17);
                                i17++;
                                ArrayList arrayList513 = arrayList30;
                                if (hashSet4.add(((l1f) obj13).a)) {
                                    arrayList31.add(obj13);
                                }
                                arrayList30 = arrayList513;
                            }
                            arrayList32 = new ArrayList(rl2.t0(arrayList31, 10));
                            size16 = arrayList31.size();
                            i18 = 0;
                            while (i18 < size16) {
                                Object obj218 = arrayList31.get(i18);
                                i18++;
                                arrayList32.add(((l1f) obj218).a);
                            }
                            setD3 = ql2.D1(arrayList32);
                            arrayList33 = new ArrayList(rl2.t0(list2, 10));
                            it12 = list2.iterator();
                            while (it12.hasNext()) {
                                arrayList33.add(vbb.d1((o0f) it12.next(), map5, v30Var2));
                            }
                            hashSet5 = new HashSet();
                            arrayList34 = new ArrayList();
                            size17 = arrayList33.size();
                            i19 = 0;
                            while (i19 < size17) {
                                int i415 = size17;
                                obj12 = arrayList33.get(i19);
                                i19++;
                                ArrayList arrayList514 = arrayList33;
                                if (hashSet5.add(((m0f) obj12).a)) {
                                    arrayList34.add(obj12);
                                }
                                size17 = i415;
                                arrayList33 = arrayList514;
                            }
                            if (z7) {
                                arrayList47 = new ArrayList();
                                size24 = arrayList34.size();
                                i26 = 0;
                                while (i26 < size24) {
                                    obj11 = arrayList34.get(i26);
                                    i26++;
                                    int i416 = size24;
                                    if (!setD3.contains(((m0f) obj11).a)) {
                                        arrayList47.add(obj11);
                                    }
                                    size24 = i416;
                                }
                                arrayList34 = arrayList47;
                            }
                            arrayList35 = new ArrayList(rl2.t0(list, 10));
                            it13 = list.iterator();
                            while (it13.hasNext()) {
                                arrayList35.add(vbb.f1((p1f) it13.next(), map5, v30Var2, false));
                            }
                            if (v4cVar2 == v4cVar3) {
                                arrayList45 = new ArrayList(rl2.t0(arrayList35, 10));
                                size21 = arrayList35.size();
                                i23 = 0;
                                while (i23 < size21) {
                                    Object obj219 = arrayList35.get(i23);
                                    i23++;
                                    arrayList45.add(((m0f) obj219).a);
                                }
                                setD4 = ql2.D1(arrayList45);
                                arrayList46 = new ArrayList();
                                size22 = arrayList28.size();
                                i24 = 0;
                                while (i24 < size22) {
                                    obj10 = arrayList28.get(i24);
                                    i24++;
                                    if (!setD4.contains(((p1f) obj10).a)) {
                                        arrayList46.add(obj10);
                                    }
                                }
                                arrayList36 = new ArrayList(rl2.t0(arrayList46, 10));
                                size23 = arrayList46.size();
                                i25 = 0;
                                while (i25 < size23) {
                                    Object obj2110 = arrayList46.get(i25);
                                    i25++;
                                    arrayList36.add(vbb.f1((p1f) obj2110, map5, v30Var2, true));
                                }
                            } else {
                                arrayList36 = mp4Var;
                            }
                            arrayListF4 = ql2.f1(arrayList35, arrayList36);
                            if (z8) {
                                arrayList44 = new ArrayList();
                                size20 = arrayListF4.size();
                                i22 = 0;
                                while (i22 < size20) {
                                    obj9 = arrayListF4.get(i22);
                                    i22++;
                                    if (!((m0f) obj9).z) {
                                        arrayList44.add(obj9);
                                    }
                                }
                                arrayListF4 = arrayList44;
                            }
                            hashSet6 = new HashSet();
                            arrayList37 = new ArrayList();
                            size18 = arrayListF4.size();
                            i20 = 0;
                            while (i20 < size18) {
                                obj8 = arrayListF4.get(i20);
                                i20++;
                                if (hashSet6.add(((m0f) obj8).a)) {
                                    arrayList37.add(obj8);
                                }
                            }
                            if (hhiVar2.i()) {
                                arrayList38 = arrayList31;
                            } else {
                                mx6Var2 = ((lcc) n5gVar2.getValue()).d;
                                if (mx6Var2 != null) {
                                    arrayList43 = new ArrayList();
                                    while (r0.hasNext()) {
                                        obaVar4 = l1fVar3.i;
                                        if (obaVar4 == null) {
                                            k3bVar2 = null;
                                        } else {
                                            k3bVar2 = new k3b(lra.n(obaVar4.a, obaVar4.b, l1fVar3.a, "-", "-"), obaVar4.c);
                                        }
                                        if (k3bVar2 != null) {
                                            arrayList43.add(k3bVar2);
                                        }
                                    }
                                    mapB1 = jk8.b0(arrayList43);
                                } else {
                                    mapB1 = np4Var;
                                }
                                if (mapB1.isEmpty()) {
                                    arrayList42 = new ArrayList(rl2.t0(arrayList31, 10));
                                    size19 = arrayList31.size();
                                    i21 = 0;
                                    while (i21 < size19) {
                                        Object obj2111 = arrayList31.get(i21);
                                        i21++;
                                        l1fVarJ2 = (l1f) obj2111;
                                        obaVar3 = l1fVarJ2.i;
                                        if (obaVar3 != null) {
                                            str2 = (String) mapB1.get(lra.n(obaVar3.a, obaVar3.b, l1fVarJ2.a, "-", "-"));
                                            if (str2 != null) {
                                                l1fVarJ2 = l1f.j(l1fVarJ2, null, null, null, oba.a(obaVar3, str2), null, null, null, null, false, 134217471);
                                            }
                                        }
                                        arrayList42.add(l1fVarJ2);
                                    }
                                    arrayList38 = arrayList42;
                                } else {
                                    arrayList38 = arrayList31;
                                }
                            }
                            if (z7) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            do {
                                value2 = n5gVar2.getValue();
                                lccVar2 = (lcc) value2;
                                v2VarK4 = ayc.k0(arrayList38);
                                v2VarK5 = ayc.k0(arrayList34);
                                v2VarK6 = ayc.k0(arrayList37);
                                mx6VarK0 = lccVar2.e;
                                if (mx6VarK0 == null) {
                                    mx6VarK0 = ayc.k0(mp4Var);
                                }
                            } while (!n5gVar2.i(value2, lcc.b(lccVar2, false, null, null, v2VarK4, mx6VarK0, v2VarK5, z9, false, v2VarK6, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -377, -1, -1, -1, 7)));
                            yecVar3.h();
                            if (hhiVar2.i()) {
                                yecVar2 = yecVar3;
                            } else {
                                yecVar2 = yecVar3;
                            }
                            List list118 = uccVar13.a;
                            arrayList39 = new ArrayList(rl2.t0(list118, 10));
                            it14 = list118.iterator();
                            while (it14.hasNext()) {
                                arrayList39.add(((p1f) it14.next()).a);
                            }
                            arrayList40 = new ArrayList(rl2.t0(list2, 10));
                            it15 = list2.iterator();
                            while (it15.hasNext()) {
                                arrayList40.add(((o0f) it15.next()).a);
                            }
                            ArrayList arrayListF16 = ql2.f1(arrayList39, arrayList40);
                            arrayList41 = new ArrayList(rl2.t0(list, 10));
                            it16 = list.iterator();
                            while (it16.hasNext()) {
                                arrayList41.add(((p1f) it16.next()).a);
                            }
                            listY2 = ql2.y1(ql2.C1(ql2.f1(arrayListF16, arrayList41)));
                            if (!listY2.isEmpty()) {
                                yecVar2.p(listY2);
                            }
                            i53.A(e9e.r(yecVar2), null, null, new ek6(yecVar2, uccVar13.d, false, (ja3) null), 3);
                            return woiVar;
                        }
                        next2 = it11.next();
                        Iterator it25 = it11;
                        if (map4.get(((p1f) next2).a) != null) {
                            arrayList26.add(next2);
                        } else {
                            arrayList27.add(next2);
                        }
                        z6 = z8;
                        it11 = it25;
                    }
                }
                return jc3Var;
        }
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        v2 v2VarK0;
        Map mapB0;
        switch (this.q) {
            case 0:
                return a((ucc) obj, ja3Var);
            case 1:
                tcc tccVar = (tcc) obj;
                yec yecVar = this.t;
                boolean zI = yecVar.p.i();
                n5g n5gVar = yecVar.R;
                while (true) {
                    Object value = n5gVar.getValue();
                    lcc lccVar = (lcc) value;
                    ja3 ja3Var2 = null;
                    if (zI) {
                        ArrayList arrayList = tccVar.b;
                        v2 v2Var = lccVar.s;
                        if (v2Var != null) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<E> it = v2Var.iterator();
                            while (it.hasNext()) {
                                vl2.x0(arrayList2, ((xw1) it.next()).b);
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int size = arrayList2.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayList2.get(i);
                                i++;
                                ev1 ev1Var = (ev1) obj2;
                                String str = ev1Var.k;
                                k3b k3bVar = str != null ? new k3b(yec.s(ev1Var), str) : null;
                                if (k3bVar != null) {
                                    arrayList3.add(k3bVar);
                                }
                            }
                            mapB0 = jk8.b0(arrayList3);
                        } else {
                            mapB0 = null;
                        }
                        if (mapB0 == null) {
                            mapB0 = np4.q;
                        }
                        v2VarK0 = yec.Y(arrayList, mapB0);
                    } else {
                        v2VarK0 = ayc.k0(tccVar.b);
                    }
                    boolean z = zI;
                    if (n5gVar.i(value, lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, v2VarK0, null, null, new fw1(3, null, null, false, false), null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -2359297, -1, -1, -1, 7))) {
                        yecVar.h();
                        if (z) {
                            ArrayList arrayList4 = tccVar.a;
                            ArrayList arrayList5 = new ArrayList();
                            int size2 = arrayList4.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList4.get(i2);
                                i2++;
                                if (((ev1) obj3).b != null) {
                                    arrayList5.add(obj3);
                                }
                            }
                            if (!arrayList5.isEmpty()) {
                                i53.A(this.u, null, null, new ycc(yecVar, arrayList5, ja3Var2, (byte) 3), 3);
                            }
                        }
                        return woi.a;
                    }
                    zI = z;
                }
                break;
            default:
                return a((ucc) obj, ja3Var);
        }
    }
}
