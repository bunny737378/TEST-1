package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class eok implements Cloneable {
    public final gok q;
    public gok t;

    public eok(gok gokVar) {
        this.q = gokVar;
        if (gokVar.g()) {
            ds.i("Default instance must be immutable.");
            throw null;
        }
        this.t = gokVar.i();
    }

    public static void a(int i, List list) {
        int size = list.size() - i;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String string = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    public static void b(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof xok) {
            List listA = ((xok) iterable).a();
            vck.b(list);
            list.size();
            Iterator it = listA.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof onk) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                onk.m(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof ipk) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof kpk) {
                kpk kpkVar = (kpk) list;
                int i = kpkVar.u + size;
                int length = kpkVar.t.length;
                if (i > length) {
                    if (length != 0) {
                        while (length < i) {
                            length = ((length * 3) / 2) + 1;
                        }
                        kpkVar.t = Arrays.copyOf(kpkVar.t, length);
                    } else {
                        kpkVar.t = new Object[Math.max(i, 10)];
                    }
                }
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    a(size2, list);
                    throw null;
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj2 = list2.get(i2);
            if (obj2 == null) {
                a(size2, list);
                throw null;
            }
            list.add(obj2);
        }
    }

    public final void c() {
        if (this.t.g()) {
            return;
        }
        gok gokVarI = this.q.i();
        jpk.b.a(gokVarI.getClass()).e(gokVarI, this.t);
        this.t = gokVarI;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final eok clone() {
        eok eokVar = (eok) this.q.s(5);
        boolean zG = this.t.g();
        gok gokVar = this.t;
        if (zG) {
            gokVar.getClass();
            jpk.b.a(gokVar.getClass()).c(gokVar);
            gokVar.h();
            gokVar = this.t;
        }
        eokVar.t = gokVar;
        return eokVar;
    }

    public final gok e() {
        boolean zG = this.t.g();
        gok gokVar = this.t;
        if (zG) {
            gokVar.getClass();
            jpk.b.a(gokVar.getClass()).c(gokVar);
            gokVar.h();
            gokVar = this.t;
        }
        gokVar.getClass();
        if (gok.q(gokVar, true)) {
            return gokVar;
        }
        throw new qpk();
    }

    public final void f(gok gokVar) {
        gok gokVar2 = this.q;
        if (gokVar != null && !gokVar2.getClass().isInstance(gokVar)) {
            ds.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        } else {
            if (gokVar2.equals(gokVar)) {
                return;
            }
            c();
            gok gokVar3 = this.t;
            jpk.b.a(gokVar3.getClass()).e(gokVar3, gokVar);
        }
    }

    public final void g(byte[] bArr, int i, aok aokVar) throws vok {
        c();
        try {
            jpk.b.a(this.t.getClass()).h(this.t, bArr, 0, i, new ie0(aokVar));
        } catch (IndexOutOfBoundsException unused) {
            vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (vok e) {
            throw e;
        } catch (IOException e2) {
            fn2.h("Reading from byte array should not throw IOException.", e2);
        }
    }
}
