package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class o3a implements List, bd7 {
    public final /* synthetic */ byte q;
    public final List t;
    public final int u;
    public int v;

    public /* synthetic */ o3a(List list, int i, int i2, byte b) {
        this.q = b;
        this.t = list;
        this.u = i;
        this.v = i2;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.q;
        int i2 = this.u;
        List list = this.t;
        int i3 = i + i2;
        switch (b) {
            case 0:
                list.add(i3, obj);
                this.v++;
                break;
            default:
                list.add(i3, obj);
                this.v++;
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.q;
        int i2 = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(i + i2, collection);
                this.v = collection.size() + this.v;
                return collection.size() > 0;
            default:
                list.addAll(i + i2, collection);
                int size = collection.size();
                this.v += size;
                return size > 0;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.q;
        List list = this.t;
        int i = this.u;
        switch (b) {
            case 0:
                int i2 = this.v - 1;
                if (i <= i2) {
                    while (true) {
                        list.remove(i2);
                        if (i2 != i) {
                            i2--;
                        }
                    }
                }
                this.v = i;
                break;
            default:
                int i3 = this.v - 1;
                if (i <= i3) {
                    while (true) {
                        list.remove(i3);
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                this.v = i;
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.q;
        List list = this.t;
        int i = this.u;
        switch (b) {
            case 0:
                int i2 = this.v;
                while (i < i2) {
                    if (e77.i(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.v;
                while (i < i3) {
                    if (e77.i(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.q) {
            case 0:
                collection.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.q;
        int i2 = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                rka.a(i, this);
                break;
            default:
                i4a.a(i, this);
                break;
        }
        return list.get(i + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.q;
        List list = this.t;
        int i = this.u;
        switch (b) {
            case 0:
                int i2 = this.v;
                for (int i3 = i; i3 < i2; i3++) {
                    if (e77.i(list.get(i3), obj)) {
                        return i3 - i;
                    }
                }
                return -1;
            default:
                int i4 = this.v;
                for (int i5 = i; i5 < i4; i5++) {
                    if (e77.i(list.get(i5), obj)) {
                        return i5 - i;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.q) {
            case 0:
                return this.v == this.u;
            default:
                return this.v == this.u;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.q) {
            case 0:
                return new m3a(this, 0, (byte) 0);
            default:
                return new m3a(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        byte b = this.q;
        List list = this.t;
        int i = this.u;
        switch (b) {
            case 0:
                int i2 = this.v - 1;
                if (i > i2) {
                    return -1;
                }
                while (!e77.i(list.get(i2), obj)) {
                    if (i2 == i) {
                        return -1;
                    }
                    i2--;
                }
                return i2 - i;
            default:
                int i3 = this.v - 1;
                if (i > i3) {
                    return -1;
                }
                while (!e77.i(list.get(i3), obj)) {
                    if (i3 == i) {
                        return -1;
                    }
                    i3--;
                }
                return i3 - i;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.q) {
            case 0:
                return new m3a(this, 0, (byte) 0);
            default:
                return new m3a(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.q;
        int i = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                int i2 = this.v;
                while (i < i2) {
                    if (e77.i(list.get(i), obj)) {
                        list.remove(i);
                        this.v--;
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.v;
                while (i < i3) {
                    if (e77.i(list.get(i), obj)) {
                        list.remove(i);
                        this.v--;
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.q) {
            case 0:
                collection.getClass();
                int i = this.v;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                return i != this.v;
            default:
                int i2 = this.v;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                return i2 != this.v;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.q;
        int i = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                collection.getClass();
                int i2 = this.v;
                int i3 = i2 - 1;
                if (i <= i3) {
                    while (true) {
                        if (!collection.contains(list.get(i3))) {
                            list.remove(i3);
                            this.v--;
                        }
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                return i2 != this.v;
            default:
                int i4 = this.v;
                int i5 = i4 - 1;
                if (i <= i5) {
                    while (true) {
                        if (!collection.contains(list.get(i5))) {
                            list.remove(i5);
                            this.v--;
                        }
                        if (i5 != i) {
                            i5--;
                        }
                    }
                }
                return i4 != this.v;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.q;
        int i2 = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                rka.a(i, this);
                break;
            default:
                i4a.a(i, this);
                break;
        }
        return list.set(i + i2, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i;
        int i2;
        switch (this.q) {
            case 0:
                i = this.v;
                i2 = this.u;
                break;
            default:
                i = this.v;
                i2 = this.u;
                break;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.q) {
            case 0:
                rka.b(i, i2, this);
                return new o3a(this, i, i2, (byte) 0);
            default:
                i4a.b(i, i2, this);
                return new o3a(this, i, i2, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.q) {
            case 0:
                objArr.getClass();
                break;
        }
        return bki.c0(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.q) {
            case 0:
                break;
        }
        return bki.b0(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.q) {
            case 0:
                return new m3a(this, i, (byte) 0);
            default:
                return new m3a(this, i, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                int i = this.v;
                this.v = i + 1;
                list.add(i, obj);
                break;
            default:
                int i2 = this.v;
                this.v = i2 + 1;
                list.add(i2, obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(this.v, collection);
                this.v = collection.size() + this.v;
                return collection.size() > 0;
            default:
                list.addAll(this.v, collection);
                int size = collection.size();
                this.v += size;
                return size > 0;
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.q;
        int i2 = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                rka.a(i, this);
                Object objRemove = list.remove(i + i2);
                this.v--;
                return objRemove;
            default:
                i4a.a(i, this);
                Object objRemove2 = list.remove(i + i2);
                this.v--;
                return objRemove2;
        }
    }
}
