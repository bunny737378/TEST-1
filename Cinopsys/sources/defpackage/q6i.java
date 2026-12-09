package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class q6i extends ojg implements ut5 {
    public Collection A;
    public LinkedHashSet B;
    public List C;
    public f7i D;
    public Iterator E;
    public byte F;
    public final /* synthetic */ f7i G;
    public final /* synthetic */ boolean H;
    public int w;
    public List x;
    public LinkedHashSet y;
    public m1d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6i(f7i f7iVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.G = f7iVar;
        this.H = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((q6i) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new q6i(this.G, this.H, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ad A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e1 A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    /* JADX WARN: Code duplicated, block: B:47:0x014d  */
    /* JADX WARN: Code duplicated, block: B:50:0x015b A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0174 A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01a3 A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, PHI: r0 r1 r2 r9 r14
      0x01a3: PHI (r0v24 java.util.List) = (r0v20 java.util.List), (r0v29 java.util.List) binds: [B:49:0x0159, B:56:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r1v23 m1d) = (r1v20 m1d), (r1v26 m1d) binds: [B:49:0x0159, B:56:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r2v12 java.util.List) = (r2v9 java.util.List), (r2v14 java.util.List) binds: [B:49:0x0159, B:56:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r9v14 int) = (r9v11 int), (r9v17 int) binds: [B:49:0x0159, B:56:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r14v5 jc3) = (r14v3 jc3), (r14v6 jc3) binds: [B:49:0x0159, B:56:0x019f] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a9 A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ee A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01f2 A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0200  */
    /* JADX WARN: Code duplicated, block: B:78:0x0205 A[Catch: Exception -> 0x020b, CancellationException -> 0x0223, TryCatch #2 {CancellationException -> 0x0223, Exception -> 0x020b, blocks: (B:7:0x0024, B:65:0x01d5, B:66:0x01d8, B:69:0x01e7, B:10:0x003d, B:51:0x016e, B:53:0x0174, B:57:0x01a3, B:59:0x01a9, B:13:0x0049, B:48:0x014f, B:50:0x015b, B:16:0x005e, B:45:0x0123, B:19:0x0071, B:41:0x0101, B:22:0x0083, B:35:0x00d8, B:37:0x00dc, B:38:0x00e1, B:25:0x0089, B:30:0x00a7, B:32:0x00ad, B:71:0x01ee, B:73:0x01f2, B:76:0x0201, B:78:0x0205, B:79:0x020a, B:28:0x0092), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:90:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:? A[LOOP:0: B:51:0x016e->B:92:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int iF;
        Object objA;
        z1b z1bVar;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        m1d m1dVar;
        ahd ahdVar;
        a09 a09Var;
        int i;
        List list;
        LinkedHashSet linkedHashSet2;
        m1d m1dVar2;
        Object objM0;
        m1d m1dVar3;
        LinkedHashSet linkedHashSet3;
        Collection collection;
        Object objU;
        List list2;
        int i2;
        Collection collection2;
        m1d m1dVar4;
        jc3 jc3Var;
        Object objD;
        List list3;
        List list4;
        List list5;
        m1d m1dVar5;
        Iterator it;
        List list6;
        int i3;
        List list7;
        f7i f7iVar;
        ahd ahdVar2;
        uq7 uq7Var;
        m1d m1dVar6;
        List list8;
        ahd ahdVar3;
        il2 il2Var;
        byte b = this.F;
        byte b2 = 4;
        byte b3 = 3;
        f7i f7iVar2 = this.G;
        ja3 ja3Var = null;
        jc3 jc3Var2 = jc3.q;
        try {
            switch (b) {
                case 0:
                    d26.N(obj);
                    iF = f7iVar2.p.f();
                    f6i f6iVar = new f6i(f7iVar2, ja3Var, b3);
                    this.w = iF;
                    this.F = (byte) 1;
                    objA = ayc.A(iF, f6iVar, this);
                    if (objA != jc3Var2) {
                        z1bVar = (z1b) objA;
                        if (z1bVar instanceof y1b) {
                            if (z1bVar instanceof x1b) {
                                throw new wv2();
                            }
                            co6 co6VarC = ((x1b) z1bVar).c("Failed to fetch watched movies");
                            String message = co6VarC.getMessage();
                            return new l60(message != null ? message : "Failed to fetch watched movies", co6VarC);
                        }
                        arrayList = ((y1b) z1bVar).a;
                        linkedHashSet = new LinkedHashSet();
                        m1dVar = new m1d();
                        ahdVar = f7iVar2.a;
                        a09Var = new a09(arrayList, linkedHashSet, f7iVar2, m1dVar, (ja3) null);
                        this.x = arrayList;
                        this.y = linkedHashSet;
                        this.z = m1dVar;
                        this.w = iF;
                        this.F = (byte) 2;
                        if (ahdVar.a(this, a09Var) != jc3Var2) {
                            i = iF;
                            list = arrayList;
                            linkedHashSet2 = linkedHashSet;
                            m1dVar2 = m1dVar;
                            if (!this.H) {
                                mv9 mv9Var = f7iVar2.c;
                                this.x = list;
                                this.y = linkedHashSet2;
                                this.z = m1dVar2;
                                this.w = i;
                                this.F = (byte) 3;
                                objM0 = leg.M0(this, new va8(ja3Var, (byte) 24), mv9Var.a, true, false);
                                if (objM0 != jc3Var2) {
                                    LinkedHashSet linkedHashSet4 = linkedHashSet2;
                                    m1dVar3 = m1dVar2;
                                    linkedHashSet3 = linkedHashSet4;
                                    collection = (Collection) objM0;
                                    q0b q0bVar = f7iVar2.r;
                                    this.x = list;
                                    this.y = null;
                                    this.z = m1dVar3;
                                    this.A = collection;
                                    this.B = linkedHashSet3;
                                    this.w = i;
                                    this.F = (byte) 4;
                                    objU = q0bVar.u(this);
                                    if (objU != jc3Var2) {
                                        list2 = list;
                                        i2 = i;
                                        collection2 = collection;
                                        m1dVar4 = m1dVar3;
                                        w5i w5iVar = new w5i(f7iVar2, ja3Var, b3);
                                        jc3Var = jc3Var2;
                                        w5i w5iVar2 = new w5i(f7iVar2, ja3Var, b2);
                                        w4i w4iVar = new w4i(f7iVar2, (byte) 3);
                                        this.x = list2;
                                        this.y = null;
                                        this.z = m1dVar4;
                                        this.A = null;
                                        this.B = null;
                                        this.w = i2;
                                        this.F = (byte) 5;
                                        objD = sqh.d(collection2, linkedHashSet3, (Set) objU, w5iVar, w5iVar2, w4iVar, this);
                                        if (objD == jc3Var) {
                                            return jc3Var;
                                        }
                                        m1dVar2 = m1dVar4;
                                        list3 = list2;
                                        v3j v3jVar = (v3j) objD;
                                        list4 = v3jVar.a;
                                        list5 = v3jVar.b;
                                        if (!list4.isEmpty()) {
                                            list4.size();
                                            m1dVar5 = m1dVar2;
                                            it = ql2.D0(list4, 500).iterator();
                                            list6 = list5;
                                            i3 = i2;
                                            list7 = list3;
                                            f7iVar = f7iVar2;
                                            while (it.hasNext()) {
                                                List list9 = (List) it.next();
                                                ahdVar3 = f7iVar.a;
                                                il2Var = new il2((byte) 10, ja3Var, f7iVar, list9);
                                                this.x = list7;
                                                this.y = null;
                                                this.z = m1dVar5;
                                                this.A = null;
                                                this.B = null;
                                                this.C = list6;
                                                this.D = f7iVar;
                                                this.E = it;
                                                this.w = i3;
                                                this.F = (byte) 6;
                                                if (ahdVar3.a(this, il2Var) == jc3Var) {
                                                    return jc3Var;
                                                }
                                            }
                                            m1dVar2 = m1dVar5;
                                            list3 = list7;
                                            i2 = i3;
                                            list5 = list6;
                                            if (list5.isEmpty()) {
                                                list = list3;
                                            } else {
                                                list5.size();
                                                ahdVar2 = f7iVar2.a;
                                                uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                                                this.x = list3;
                                                this.y = null;
                                                this.z = m1dVar2;
                                                this.A = null;
                                                this.B = null;
                                                this.C = null;
                                                this.D = null;
                                                this.E = null;
                                                this.w = i2;
                                                this.F = (byte) 7;
                                                if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                                    return jc3Var;
                                                }
                                                m1dVar6 = m1dVar2;
                                                list8 = list3;
                                                list = list8;
                                                m1dVar2 = m1dVar6;
                                            }
                                        } else if (list5.isEmpty()) {
                                            list5.size();
                                            ahdVar2 = f7iVar2.a;
                                            uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                                            this.x = list3;
                                            this.y = null;
                                            this.z = m1dVar2;
                                            this.A = null;
                                            this.B = null;
                                            this.C = null;
                                            this.D = null;
                                            this.E = null;
                                            this.w = i2;
                                            this.F = (byte) 7;
                                            if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                                return jc3Var;
                                            }
                                            m1dVar6 = m1dVar2;
                                            list8 = list3;
                                            list = list8;
                                            m1dVar2 = m1dVar6;
                                        } else {
                                            list = list3;
                                        }
                                        list.size();
                                    }
                                }
                            } else {
                                list.size();
                            }
                            int i4 = m1dVar2.q;
                            return new m60(new z0j(list.size(), m1dVar2.q == 0));
                        }
                    }
                    return jc3Var2;
                case 1:
                    iF = this.w;
                    d26.N(obj);
                    objA = obj;
                    z1bVar = (z1b) objA;
                    if (z1bVar instanceof y1b) {
                        if (z1bVar instanceof x1b) {
                            throw new wv2();
                        }
                        co6 co6VarC2 = ((x1b) z1bVar).c("Failed to fetch watched movies");
                        String message2 = co6VarC2.getMessage();
                        return new l60(message2 != null ? message2 : "Failed to fetch watched movies", co6VarC2);
                    }
                    arrayList = ((y1b) z1bVar).a;
                    linkedHashSet = new LinkedHashSet();
                    m1dVar = new m1d();
                    ahdVar = f7iVar2.a;
                    a09Var = new a09(arrayList, linkedHashSet, f7iVar2, m1dVar, (ja3) null);
                    this.x = arrayList;
                    this.y = linkedHashSet;
                    this.z = m1dVar;
                    this.w = iF;
                    this.F = (byte) 2;
                    if (ahdVar.a(this, a09Var) != jc3Var2) {
                        i = iF;
                        list = arrayList;
                        linkedHashSet2 = linkedHashSet;
                        m1dVar2 = m1dVar;
                        if (!this.H) {
                            list.size();
                        } else {
                            mv9 mv9Var2 = f7iVar2.c;
                            this.x = list;
                            this.y = linkedHashSet2;
                            this.z = m1dVar2;
                            this.w = i;
                            this.F = (byte) 3;
                            objM0 = leg.M0(this, new va8(ja3Var, (byte) 24), mv9Var2.a, true, false);
                            if (objM0 != jc3Var2) {
                                LinkedHashSet linkedHashSet5 = linkedHashSet2;
                                m1dVar3 = m1dVar2;
                                linkedHashSet3 = linkedHashSet5;
                                collection = (Collection) objM0;
                                q0b q0bVar2 = f7iVar2.r;
                                this.x = list;
                                this.y = null;
                                this.z = m1dVar3;
                                this.A = collection;
                                this.B = linkedHashSet3;
                                this.w = i;
                                this.F = (byte) 4;
                                objU = q0bVar2.u(this);
                                if (objU != jc3Var2) {
                                    list2 = list;
                                    i2 = i;
                                    collection2 = collection;
                                    m1dVar4 = m1dVar3;
                                    w5i w5iVar3 = new w5i(f7iVar2, ja3Var, b3);
                                    jc3Var = jc3Var2;
                                    w5i w5iVar4 = new w5i(f7iVar2, ja3Var, b2);
                                    w4i w4iVar2 = new w4i(f7iVar2, (byte) 3);
                                    this.x = list2;
                                    this.y = null;
                                    this.z = m1dVar4;
                                    this.A = null;
                                    this.B = null;
                                    this.w = i2;
                                    this.F = (byte) 5;
                                    objD = sqh.d(collection2, linkedHashSet3, (Set) objU, w5iVar3, w5iVar4, w4iVar2, this);
                                    if (objD == jc3Var) {
                                        return jc3Var;
                                    }
                                    m1dVar2 = m1dVar4;
                                    list3 = list2;
                                    v3j v3jVar2 = (v3j) objD;
                                    list4 = v3jVar2.a;
                                    list5 = v3jVar2.b;
                                    if (!list4.isEmpty()) {
                                        list4.size();
                                        m1dVar5 = m1dVar2;
                                        it = ql2.D0(list4, 500).iterator();
                                        list6 = list5;
                                        i3 = i2;
                                        list7 = list3;
                                        f7iVar = f7iVar2;
                                        while (it.hasNext()) {
                                            List list10 = (List) it.next();
                                            ahdVar3 = f7iVar.a;
                                            il2Var = new il2((byte) 10, ja3Var, f7iVar, list10);
                                            this.x = list7;
                                            this.y = null;
                                            this.z = m1dVar5;
                                            this.A = null;
                                            this.B = null;
                                            this.C = list6;
                                            this.D = f7iVar;
                                            this.E = it;
                                            this.w = i3;
                                            this.F = (byte) 6;
                                            if (ahdVar3.a(this, il2Var) == jc3Var) {
                                                return jc3Var;
                                            }
                                        }
                                        m1dVar2 = m1dVar5;
                                        list3 = list7;
                                        i2 = i3;
                                        list5 = list6;
                                        if (list5.isEmpty()) {
                                            list5.size();
                                            ahdVar2 = f7iVar2.a;
                                            uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                                            this.x = list3;
                                            this.y = null;
                                            this.z = m1dVar2;
                                            this.A = null;
                                            this.B = null;
                                            this.C = null;
                                            this.D = null;
                                            this.E = null;
                                            this.w = i2;
                                            this.F = (byte) 7;
                                            if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                                return jc3Var;
                                            }
                                            m1dVar6 = m1dVar2;
                                            list8 = list3;
                                            list = list8;
                                            m1dVar2 = m1dVar6;
                                        } else {
                                            list = list3;
                                        }
                                    } else if (list5.isEmpty()) {
                                        list5.size();
                                        ahdVar2 = f7iVar2.a;
                                        uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                                        this.x = list3;
                                        this.y = null;
                                        this.z = m1dVar2;
                                        this.A = null;
                                        this.B = null;
                                        this.C = null;
                                        this.D = null;
                                        this.E = null;
                                        this.w = i2;
                                        this.F = (byte) 7;
                                        if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                            return jc3Var;
                                        }
                                        m1dVar6 = m1dVar2;
                                        list8 = list3;
                                        list = list8;
                                        m1dVar2 = m1dVar6;
                                    } else {
                                        list = list3;
                                    }
                                    list.size();
                                }
                            }
                        }
                        int i5 = m1dVar2.q;
                        return new m60(new z0j(list.size(), m1dVar2.q == 0));
                    }
                    return jc3Var2;
                case 2:
                    i = this.w;
                    m1dVar2 = this.z;
                    linkedHashSet2 = this.y;
                    list = this.x;
                    d26.N(obj);
                    if (!this.H) {
                        mv9 mv9Var3 = f7iVar2.c;
                        this.x = list;
                        this.y = linkedHashSet2;
                        this.z = m1dVar2;
                        this.w = i;
                        this.F = (byte) 3;
                        objM0 = leg.M0(this, new va8(ja3Var, (byte) 24), mv9Var3.a, true, false);
                        if (objM0 != jc3Var2) {
                            LinkedHashSet linkedHashSet6 = linkedHashSet2;
                            m1dVar3 = m1dVar2;
                            linkedHashSet3 = linkedHashSet6;
                            collection = (Collection) objM0;
                            q0b q0bVar3 = f7iVar2.r;
                            this.x = list;
                            this.y = null;
                            this.z = m1dVar3;
                            this.A = collection;
                            this.B = linkedHashSet3;
                            this.w = i;
                            this.F = (byte) 4;
                            objU = q0bVar3.u(this);
                            if (objU != jc3Var2) {
                                list2 = list;
                                i2 = i;
                                collection2 = collection;
                                m1dVar4 = m1dVar3;
                                w5i w5iVar5 = new w5i(f7iVar2, ja3Var, b3);
                                jc3Var = jc3Var2;
                                w5i w5iVar6 = new w5i(f7iVar2, ja3Var, b2);
                                w4i w4iVar3 = new w4i(f7iVar2, (byte) 3);
                                this.x = list2;
                                this.y = null;
                                this.z = m1dVar4;
                                this.A = null;
                                this.B = null;
                                this.w = i2;
                                this.F = (byte) 5;
                                objD = sqh.d(collection2, linkedHashSet3, (Set) objU, w5iVar5, w5iVar6, w4iVar3, this);
                                if (objD == jc3Var) {
                                    return jc3Var;
                                }
                                m1dVar2 = m1dVar4;
                                list3 = list2;
                                v3j v3jVar3 = (v3j) objD;
                                list4 = v3jVar3.a;
                                list5 = v3jVar3.b;
                                if (!list4.isEmpty()) {
                                    list4.size();
                                    m1dVar5 = m1dVar2;
                                    it = ql2.D0(list4, 500).iterator();
                                    list6 = list5;
                                    i3 = i2;
                                    list7 = list3;
                                    f7iVar = f7iVar2;
                                    while (it.hasNext()) {
                                        List list11 = (List) it.next();
                                        ahdVar3 = f7iVar.a;
                                        il2Var = new il2((byte) 10, ja3Var, f7iVar, list11);
                                        this.x = list7;
                                        this.y = null;
                                        this.z = m1dVar5;
                                        this.A = null;
                                        this.B = null;
                                        this.C = list6;
                                        this.D = f7iVar;
                                        this.E = it;
                                        this.w = i3;
                                        this.F = (byte) 6;
                                        if (ahdVar3.a(this, il2Var) == jc3Var) {
                                            return jc3Var;
                                        }
                                    }
                                    m1dVar2 = m1dVar5;
                                    list3 = list7;
                                    i2 = i3;
                                    list5 = list6;
                                    if (list5.isEmpty()) {
                                        list5.size();
                                        ahdVar2 = f7iVar2.a;
                                        uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                                        this.x = list3;
                                        this.y = null;
                                        this.z = m1dVar2;
                                        this.A = null;
                                        this.B = null;
                                        this.C = null;
                                        this.D = null;
                                        this.E = null;
                                        this.w = i2;
                                        this.F = (byte) 7;
                                        if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                            return jc3Var;
                                        }
                                        m1dVar6 = m1dVar2;
                                        list8 = list3;
                                        list = list8;
                                        m1dVar2 = m1dVar6;
                                    } else {
                                        list = list3;
                                    }
                                } else if (list5.isEmpty()) {
                                    list5.size();
                                    ahdVar2 = f7iVar2.a;
                                    uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                                    this.x = list3;
                                    this.y = null;
                                    this.z = m1dVar2;
                                    this.A = null;
                                    this.B = null;
                                    this.C = null;
                                    this.D = null;
                                    this.E = null;
                                    this.w = i2;
                                    this.F = (byte) 7;
                                    if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                        return jc3Var;
                                    }
                                    m1dVar6 = m1dVar2;
                                    list8 = list3;
                                    list = list8;
                                    m1dVar2 = m1dVar6;
                                } else {
                                    list = list3;
                                }
                                list.size();
                            }
                        }
                        return jc3Var2;
                    }
                    list.size();
                    int i6 = m1dVar2.q;
                    return new m60(new z0j(list.size(), m1dVar2.q == 0));
                case 3:
                    i = this.w;
                    m1d m1dVar7 = this.z;
                    LinkedHashSet linkedHashSet7 = this.y;
                    list = this.x;
                    d26.N(obj);
                    m1dVar3 = m1dVar7;
                    linkedHashSet3 = linkedHashSet7;
                    objM0 = obj;
                    collection = (Collection) objM0;
                    q0b q0bVar4 = f7iVar2.r;
                    this.x = list;
                    this.y = null;
                    this.z = m1dVar3;
                    this.A = collection;
                    this.B = linkedHashSet3;
                    this.w = i;
                    this.F = (byte) 4;
                    objU = q0bVar4.u(this);
                    if (objU != jc3Var2) {
                        list2 = list;
                        i2 = i;
                        collection2 = collection;
                        m1dVar4 = m1dVar3;
                        w5i w5iVar7 = new w5i(f7iVar2, ja3Var, b3);
                        jc3Var = jc3Var2;
                        w5i w5iVar8 = new w5i(f7iVar2, ja3Var, b2);
                        w4i w4iVar4 = new w4i(f7iVar2, (byte) 3);
                        this.x = list2;
                        this.y = null;
                        this.z = m1dVar4;
                        this.A = null;
                        this.B = null;
                        this.w = i2;
                        this.F = (byte) 5;
                        objD = sqh.d(collection2, linkedHashSet3, (Set) objU, w5iVar7, w5iVar8, w4iVar4, this);
                        if (objD == jc3Var) {
                            return jc3Var;
                        }
                        m1dVar2 = m1dVar4;
                        list3 = list2;
                        v3j v3jVar4 = (v3j) objD;
                        list4 = v3jVar4.a;
                        list5 = v3jVar4.b;
                        if (!list4.isEmpty()) {
                            list4.size();
                            m1dVar5 = m1dVar2;
                            it = ql2.D0(list4, 500).iterator();
                            list6 = list5;
                            i3 = i2;
                            list7 = list3;
                            f7iVar = f7iVar2;
                            while (it.hasNext()) {
                                List list12 = (List) it.next();
                                ahdVar3 = f7iVar.a;
                                il2Var = new il2((byte) 10, ja3Var, f7iVar, list12);
                                this.x = list7;
                                this.y = null;
                                this.z = m1dVar5;
                                this.A = null;
                                this.B = null;
                                this.C = list6;
                                this.D = f7iVar;
                                this.E = it;
                                this.w = i3;
                                this.F = (byte) 6;
                                if (ahdVar3.a(this, il2Var) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                            m1dVar2 = m1dVar5;
                            list3 = list7;
                            i2 = i3;
                            list5 = list6;
                            if (list5.isEmpty()) {
                                list5.size();
                                ahdVar2 = f7iVar2.a;
                                uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                                this.x = list3;
                                this.y = null;
                                this.z = m1dVar2;
                                this.A = null;
                                this.B = null;
                                this.C = null;
                                this.D = null;
                                this.E = null;
                                this.w = i2;
                                this.F = (byte) 7;
                                if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                    return jc3Var;
                                }
                                m1dVar6 = m1dVar2;
                                list8 = list3;
                                list = list8;
                                m1dVar2 = m1dVar6;
                            } else {
                                list = list3;
                            }
                        } else if (list5.isEmpty()) {
                            list5.size();
                            ahdVar2 = f7iVar2.a;
                            uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                            this.x = list3;
                            this.y = null;
                            this.z = m1dVar2;
                            this.A = null;
                            this.B = null;
                            this.C = null;
                            this.D = null;
                            this.E = null;
                            this.w = i2;
                            this.F = (byte) 7;
                            if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                return jc3Var;
                            }
                            m1dVar6 = m1dVar2;
                            list8 = list3;
                            list = list8;
                            m1dVar2 = m1dVar6;
                        } else {
                            list = list3;
                        }
                        list.size();
                        int i7 = m1dVar2.q;
                        return new m60(new z0j(list.size(), m1dVar2.q == 0));
                    }
                    return jc3Var2;
                case 4:
                    int i8 = this.w;
                    linkedHashSet3 = this.B;
                    Collection collection3 = this.A;
                    m1d m1dVar8 = this.z;
                    List list13 = this.x;
                    d26.N(obj);
                    objU = obj;
                    list2 = list13;
                    m1dVar4 = m1dVar8;
                    i2 = i8;
                    collection2 = collection3;
                    w5i w5iVar9 = new w5i(f7iVar2, ja3Var, b3);
                    jc3Var = jc3Var2;
                    w5i w5iVar10 = new w5i(f7iVar2, ja3Var, b2);
                    w4i w4iVar5 = new w4i(f7iVar2, (byte) 3);
                    this.x = list2;
                    this.y = null;
                    this.z = m1dVar4;
                    this.A = null;
                    this.B = null;
                    this.w = i2;
                    this.F = (byte) 5;
                    objD = sqh.d(collection2, linkedHashSet3, (Set) objU, w5iVar9, w5iVar10, w4iVar5, this);
                    if (objD == jc3Var) {
                        return jc3Var;
                    }
                    m1dVar2 = m1dVar4;
                    list3 = list2;
                    v3j v3jVar5 = (v3j) objD;
                    list4 = v3jVar5.a;
                    list5 = v3jVar5.b;
                    if (!list4.isEmpty()) {
                        list4.size();
                        m1dVar5 = m1dVar2;
                        it = ql2.D0(list4, 500).iterator();
                        list6 = list5;
                        i3 = i2;
                        list7 = list3;
                        f7iVar = f7iVar2;
                        while (it.hasNext()) {
                            List list14 = (List) it.next();
                            ahdVar3 = f7iVar.a;
                            il2Var = new il2((byte) 10, ja3Var, f7iVar, list14);
                            this.x = list7;
                            this.y = null;
                            this.z = m1dVar5;
                            this.A = null;
                            this.B = null;
                            this.C = list6;
                            this.D = f7iVar;
                            this.E = it;
                            this.w = i3;
                            this.F = (byte) 6;
                            if (ahdVar3.a(this, il2Var) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        m1dVar2 = m1dVar5;
                        list3 = list7;
                        i2 = i3;
                        list5 = list6;
                        if (list5.isEmpty()) {
                            list5.size();
                            ahdVar2 = f7iVar2.a;
                            uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                            this.x = list3;
                            this.y = null;
                            this.z = m1dVar2;
                            this.A = null;
                            this.B = null;
                            this.C = null;
                            this.D = null;
                            this.E = null;
                            this.w = i2;
                            this.F = (byte) 7;
                            if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                return jc3Var;
                            }
                            m1dVar6 = m1dVar2;
                            list8 = list3;
                            list = list8;
                            m1dVar2 = m1dVar6;
                        } else {
                            list = list3;
                        }
                    } else if (list5.isEmpty()) {
                        list5.size();
                        ahdVar2 = f7iVar2.a;
                        uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                        this.x = list3;
                        this.y = null;
                        this.z = m1dVar2;
                        this.A = null;
                        this.B = null;
                        this.C = null;
                        this.D = null;
                        this.E = null;
                        this.w = i2;
                        this.F = (byte) 7;
                        if (ahdVar2.a(this, uq7Var) == jc3Var) {
                            return jc3Var;
                        }
                        m1dVar6 = m1dVar2;
                        list8 = list3;
                        list = list8;
                        m1dVar2 = m1dVar6;
                    } else {
                        list = list3;
                    }
                    list.size();
                    int i9 = m1dVar2.q;
                    return new m60(new z0j(list.size(), m1dVar2.q == 0));
                case 5:
                    int i10 = this.w;
                    m1dVar2 = this.z;
                    list3 = this.x;
                    d26.N(obj);
                    i2 = i10;
                    jc3Var = jc3Var2;
                    objD = obj;
                    v3j v3jVar6 = (v3j) objD;
                    list4 = v3jVar6.a;
                    list5 = v3jVar6.b;
                    if (!list4.isEmpty()) {
                        list4.size();
                        m1dVar5 = m1dVar2;
                        it = ql2.D0(list4, 500).iterator();
                        list6 = list5;
                        i3 = i2;
                        list7 = list3;
                        f7iVar = f7iVar2;
                        while (it.hasNext()) {
                            List list15 = (List) it.next();
                            ahdVar3 = f7iVar.a;
                            il2Var = new il2((byte) 10, ja3Var, f7iVar, list15);
                            this.x = list7;
                            this.y = null;
                            this.z = m1dVar5;
                            this.A = null;
                            this.B = null;
                            this.C = list6;
                            this.D = f7iVar;
                            this.E = it;
                            this.w = i3;
                            this.F = (byte) 6;
                            if (ahdVar3.a(this, il2Var) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        m1dVar2 = m1dVar5;
                        list3 = list7;
                        i2 = i3;
                        list5 = list6;
                        if (list5.isEmpty()) {
                            list5.size();
                            ahdVar2 = f7iVar2.a;
                            uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                            this.x = list3;
                            this.y = null;
                            this.z = m1dVar2;
                            this.A = null;
                            this.B = null;
                            this.C = null;
                            this.D = null;
                            this.E = null;
                            this.w = i2;
                            this.F = (byte) 7;
                            if (ahdVar2.a(this, uq7Var) == jc3Var) {
                                return jc3Var;
                            }
                            m1dVar6 = m1dVar2;
                            list8 = list3;
                            list = list8;
                            m1dVar2 = m1dVar6;
                        } else {
                            list = list3;
                        }
                    } else if (list5.isEmpty()) {
                        list5.size();
                        ahdVar2 = f7iVar2.a;
                        uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                        this.x = list3;
                        this.y = null;
                        this.z = m1dVar2;
                        this.A = null;
                        this.B = null;
                        this.C = null;
                        this.D = null;
                        this.E = null;
                        this.w = i2;
                        this.F = (byte) 7;
                        if (ahdVar2.a(this, uq7Var) == jc3Var) {
                            return jc3Var;
                        }
                        m1dVar6 = m1dVar2;
                        list8 = list3;
                        list = list8;
                        m1dVar2 = m1dVar6;
                    } else {
                        list = list3;
                    }
                    list.size();
                    int i11 = m1dVar2.q;
                    return new m60(new z0j(list.size(), m1dVar2.q == 0));
                case 6:
                    i3 = this.w;
                    it = this.E;
                    f7iVar = this.D;
                    list6 = this.C;
                    m1dVar5 = this.z;
                    list7 = this.x;
                    d26.N(obj);
                    jc3Var = jc3Var2;
                    while (it.hasNext()) {
                        List list16 = (List) it.next();
                        ahdVar3 = f7iVar.a;
                        il2Var = new il2((byte) 10, ja3Var, f7iVar, list16);
                        this.x = list7;
                        this.y = null;
                        this.z = m1dVar5;
                        this.A = null;
                        this.B = null;
                        this.C = list6;
                        this.D = f7iVar;
                        this.E = it;
                        this.w = i3;
                        this.F = (byte) 6;
                        if (ahdVar3.a(this, il2Var) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    m1dVar2 = m1dVar5;
                    list3 = list7;
                    i2 = i3;
                    list5 = list6;
                    if (list5.isEmpty()) {
                        list5.size();
                        ahdVar2 = f7iVar2.a;
                        uq7Var = new uq7(list5, f7iVar2, (ja3) null);
                        this.x = list3;
                        this.y = null;
                        this.z = m1dVar2;
                        this.A = null;
                        this.B = null;
                        this.C = null;
                        this.D = null;
                        this.E = null;
                        this.w = i2;
                        this.F = (byte) 7;
                        if (ahdVar2.a(this, uq7Var) == jc3Var) {
                            return jc3Var;
                        }
                        m1dVar6 = m1dVar2;
                        list8 = list3;
                        list = list8;
                        m1dVar2 = m1dVar6;
                    } else {
                        list = list3;
                    }
                    list.size();
                    int i12 = m1dVar2.q;
                    return new m60(new z0j(list.size(), m1dVar2.q == 0));
                case 7:
                    m1dVar6 = this.z;
                    list8 = this.x;
                    d26.N(obj);
                    list = list8;
                    m1dVar2 = m1dVar6;
                    list.size();
                    int i13 = m1dVar2.q;
                    return new m60(new z0j(list.size(), m1dVar2.q == 0));
                default:
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(f7iVar2.u.a, "Failed pullMoviesWatchedNew", e2);
            String message3 = e2.getMessage();
            if (message3 == null) {
                message3 = "Unknown error";
            }
            return new l60(message3, e2);
        }
    }
}
