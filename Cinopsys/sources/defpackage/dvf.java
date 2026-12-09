package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class dvf extends v2 {
    public static final dvf t = new dvf(new Object[0]);
    public final Object[] q;

    public dvf(Object[] objArr) {
        this.q = objArr;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.q.length;
    }

    @Override // defpackage.v2
    public final v2 d(Collection collection) {
        if (collection.isEmpty()) {
            return this;
        }
        Object[] objArr = this.q;
        if (collection.size() + objArr.length > 32) {
            leb lebVarF = f();
            lebVarF.addAll(collection);
            return lebVarF.f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new dvf(objArrCopyOf);
    }

    @Override // defpackage.v2
    public final leb f() {
        return new leb(this, null, this.q, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.q;
        i53.g(i, objArr.length);
        return objArr[i];
    }

    @Override // defpackage.j2, java.util.List
    public final int indexOf(Object obj) {
        return ze0.T0(this.q, obj);
    }

    @Override // defpackage.v2
    public final v2 l(gt5 gt5Var) {
        Object[] objArr = this.q;
        int length = objArr.length;
        int length2 = objArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length2; i2++) {
            if (((Boolean) gt5Var.j(objArr[i2])).booleanValue()) {
                length--;
                i |= 1 << i2;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        if (length == 0) {
            return t;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
        int length3 = objArr.length;
        for (int i3 = iNumberOfTrailingZeros + 1; i3 < length3; i3++) {
            if (((i >>> i3) & 1) == 0) {
                objArrCopyOf[iNumberOfTrailingZeros] = objArr[i3];
                iNumberOfTrailingZeros++;
            }
        }
        return new dvf(objArrCopyOf);
    }

    @Override // defpackage.j2, java.util.List
    public final int lastIndexOf(Object obj) {
        return ze0.W0(this.q, obj);
    }

    @Override // defpackage.j2, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.q;
        i53.h(i, objArr.length);
        return new fp1(objArr, i, objArr.length);
    }
}
