package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jo3 {
    public final /* synthetic */ v4a a;
    public final /* synthetic */ j1d b;
    public final /* synthetic */ o1d c;
    public final /* synthetic */ mp3 d;

    public jo3(v4a v4aVar, j1d j1dVar, o1d o1dVar, mp3 mp3Var) {
        this.a = v4aVar;
        this.b = j1dVar;
        this.c = o1dVar;
        this.d = mp3Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a1 A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #0 {all -> 0x00c1, blocks: (B:19:0x0047, B:29:0x0099, B:31:0x00a1), top: B:50:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(zn3 zn3Var, la3 la3Var) throws Throwable {
        io3 io3Var;
        v4a v4aVar;
        j1d j1dVar;
        o1d o1dVar;
        mp3 mp3Var;
        v4a v4aVar2;
        v4a v4aVar3;
        o1d o1dVar2;
        Object obj;
        if (la3Var instanceof io3) {
            io3Var = (io3) la3Var;
            int i = io3Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                io3Var.C = i - Integer.MIN_VALUE;
            } else {
                io3Var = new io3(this, la3Var);
            }
        } else {
            io3Var = new io3(this, la3Var);
        }
        Object obj2 = io3Var.A;
        int i2 = io3Var.C;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj2);
                io3Var.v = zn3Var;
                v4aVar = this.a;
                io3Var.w = v4aVar;
                j1dVar = this.b;
                io3Var.x = j1dVar;
                o1dVar = this.c;
                io3Var.y = o1dVar;
                mp3Var = this.d;
                io3Var.z = mp3Var;
                io3Var.C = 1;
                if (v4aVar.c(io3Var) != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = io3Var.y;
                    o1dVar2 = (o1d) io3Var.x;
                    v4aVar2 = io3Var.w;
                    try {
                        d26.N(obj2);
                        o1dVar2.q = obj;
                        Object obj3 = o1dVar2.q;
                        v4aVar2.g(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        v4aVar2.g(null);
                        throw th;
                    }
                }
                mp3Var = (mp3) io3Var.y;
                o1dVar2 = (o1d) io3Var.x;
                v4aVar3 = io3Var.w;
                try {
                    d26.N(obj2);
                    if (!e77.i(obj2, o1dVar2.q)) {
                        io3Var.v = null;
                        io3Var.w = v4aVar3;
                        io3Var.x = o1dVar2;
                        io3Var.y = obj2;
                        io3Var.C = 3;
                        if (mp3Var.j(obj2, false, io3Var) != jc3Var) {
                            obj = obj2;
                            v4aVar2 = v4aVar3;
                            o1dVar2.q = obj;
                        }
                        return jc3Var;
                    }
                    v4aVar2 = v4aVar3;
                    Object obj4 = o1dVar2.q;
                    v4aVar2.g(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2 = v4aVar3;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            mp3Var = io3Var.z;
            o1d o1dVar3 = (o1d) io3Var.y;
            j1dVar = (j1d) io3Var.x;
            v4a v4aVar4 = io3Var.w;
            zn3 zn3Var2 = io3Var.v;
            d26.N(obj2);
            o1dVar = o1dVar3;
            zn3Var = zn3Var2;
            v4aVar = v4aVar4;
            if (j1dVar.q) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = o1dVar.q;
            io3Var.v = null;
            io3Var.w = v4aVar;
            io3Var.x = o1dVar;
            io3Var.y = mp3Var;
            io3Var.z = null;
            io3Var.C = 2;
            Object objP = zn3Var.p(obj5, io3Var);
            if (objP != jc3Var) {
                v4aVar3 = v4aVar;
                obj2 = objP;
                o1dVar2 = o1dVar;
                if (!e77.i(obj2, o1dVar2.q)) {
                    io3Var.v = null;
                    io3Var.w = v4aVar3;
                    io3Var.x = o1dVar2;
                    io3Var.y = obj2;
                    io3Var.C = 3;
                    if (mp3Var.j(obj2, false, io3Var) != jc3Var) {
                        obj = obj2;
                        v4aVar2 = v4aVar3;
                        o1dVar2.q = obj;
                    }
                } else {
                    v4aVar2 = v4aVar3;
                }
                Object obj6 = o1dVar2.q;
                v4aVar2.g(null);
                return obj6;
            }
            return jc3Var;
        } catch (Throwable th3) {
            th = th3;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }
}
