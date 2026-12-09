package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class muk {
    public final gi a;
    public gi b;
    public final w1 c;
    public final fjk d;

    public muk() {
        gi giVar = new gi();
        this.a = giVar;
        this.b = ((gi) giVar.b).h();
        this.c = new w1((byte) 27);
        this.d = new fjk((byte) 8);
        final byte b = 1;
        Callable callable = new Callable(this) { // from class: hkk
            public final /* synthetic */ muk b;

            {
                this.b = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                byte b2 = b;
                muk mukVar = this.b;
                switch (b2) {
                    case 0:
                        return new x6l(mukVar.c);
                    default:
                        return new x6l(mukVar.d);
                }
            }
        };
        HashMap map = (HashMap) ((z8a) giVar.d).t;
        map.put("internal.registerCallback", callable);
        final byte b2 = 0;
        map.put("internal.eventLogger", new Callable(this) { // from class: hkk
            public final /* synthetic */ muk b;

            {
                this.b = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                byte b3 = b2;
                muk mukVar = this.b;
                switch (b3) {
                    case 0:
                        return new x6l(mukVar.c);
                    default:
                        return new x6l(mukVar.d);
                }
            }
        });
    }

    public final boolean a(jkk jkkVar) throws pwk {
        w1 w1Var = this.c;
        try {
            w1Var.t = jkkVar;
            w1Var.u = jkkVar.clone();
            ((ArrayList) w1Var.v).clear();
            ((gi) this.a.c).j("runtime.counter", new cpk(Double.valueOf(0.0d)));
            this.d.d(this.b.h(), w1Var);
            return (((jkk) w1Var.u).equals((jkk) w1Var.t) && ((ArrayList) w1Var.v).isEmpty()) ? false : true;
        } catch (Throwable th) {
            throw new pwk(th);
        }
    }

    public final void b(o8l o8lVar) {
        upk upkVar;
        try {
            gi giVar = this.a;
            this.b = ((gi) giVar.b).h();
            if (giVar.e(this.b, (s8l[]) o8lVar.t().toArray(new s8l[0])) instanceof kok) {
                throw new IllegalStateException("Program loading failed");
            }
            for (m8l m8lVar : o8lVar.u().t()) {
                List listU = m8lVar.u();
                String strT = m8lVar.t();
                Iterator it = listU.iterator();
                while (it.hasNext()) {
                    dsk dskVarE = giVar.e(this.b, (s8l) it.next());
                    if (!(dskVarE instanceof yrk)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    gi giVar2 = this.b;
                    vjk vjkVar = u1l.a;
                    if (giVar2.i(strT)) {
                        dsk dskVarL = giVar2.l(strT);
                        if (!(dskVarL instanceof upk)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strT)));
                        }
                        upkVar = (upk) dskVarL;
                    } else {
                        upkVar = null;
                    }
                    if (upkVar == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strT)));
                    }
                    upkVar.a(this.b, Collections.singletonList(dskVarE));
                }
            }
        } catch (Throwable th) {
            throw new pwk(th);
        }
    }
}
