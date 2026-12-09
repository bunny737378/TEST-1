package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class uj9 implements Menu {
    public static final int[] y = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean d;
    public sj9 e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public boolean k;
    public CharSequence m;
    public Drawable n;
    public View o;
    public zj9 v;
    public boolean x;
    public boolean l = false;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public final ArrayList t = new ArrayList();
    public final CopyOnWriteArrayList u = new CopyOnWriteArrayList();
    public boolean w = false;

    public uj9(Context context) {
        boolean zE;
        boolean z = false;
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = gzi.a;
            if (Build.VERSION.SDK_INT >= 28) {
                zE = l50.E(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zE = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zE) {
                z = true;
            }
        }
        this.d = z;
    }

    public final zj9 a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            ds.i("order does not contain a valid category.");
            return null;
        }
        int i6 = (y[i5] << 16) | (65535 & i3);
        zj9 zj9Var = new zj9(this, i, i2, i3, i6, charSequence, this.l ? 1 : 0);
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((zj9) arrayList.get(size)).d <= i6) {
                i4 = size + 1;
                arrayList.add(i4, zj9Var);
                q(true);
                return zj9Var;
            }
        }
        i4 = 0;
        arrayList.add(i4, zj9Var);
        q(true);
        return zj9Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            zj9 zj9VarA = a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            zj9VarA.setIcon(resolveInfo.loadIcon(packageManager));
            zj9VarA.g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = zj9VarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        zj9 zj9VarA = a(i, i2, i3, charSequence);
        qdg qdgVar = new qdg(this.a, this, zj9VarA);
        zj9VarA.o = qdgVar;
        qdgVar.setHeaderTitle(zj9VarA.e);
        return qdgVar;
    }

    public final void b(tk9 tk9Var) {
        c(tk9Var, this.a);
    }

    public final void c(tk9 tk9Var, Context context) {
        this.u.add(new WeakReference(tk9Var));
        tk9Var.k(context, this);
        this.k = true;
    }

    @Override // android.view.Menu
    public final void clear() {
        zj9 zj9Var = this.v;
        if (zj9Var != null) {
            e(zj9Var);
        }
        this.f.clear();
        q(true);
    }

    public final void clearHeader() {
        this.n = null;
        this.m = null;
        this.o = null;
        q(false);
    }

    @Override // android.view.Menu
    public final void close() {
        d(true);
    }

    public final void d(boolean z) {
        if (this.s) {
            return;
        }
        this.s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            tk9 tk9Var = (tk9) weakReference.get();
            if (tk9Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                tk9Var.a(this, z);
            }
        }
        this.s = false;
    }

    public boolean e(zj9 zj9Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zE = false;
        if (!copyOnWriteArrayList.isEmpty() && this.v == zj9Var) {
            z();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                tk9 tk9Var = (tk9) weakReference.get();
                if (tk9Var != null) {
                    zE = tk9Var.e(zj9Var);
                    if (zE) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            y();
            if (zE) {
                this.v = null;
            }
        }
        return zE;
    }

    public boolean f(uj9 uj9Var, MenuItem menuItem) {
        sj9 sj9Var = this.e;
        return sj9Var != null && sj9Var.b(uj9Var, menuItem);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zj9 zj9Var = (zj9) arrayList.get(i2);
            if (zj9Var.a == i) {
                return zj9Var;
            }
            if (zj9Var.hasSubMenu() && (menuItemFindItem = zj9Var.o.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public boolean g(zj9 zj9Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zH = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        z();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            tk9 tk9Var = (tk9) weakReference.get();
            if (tk9Var != null) {
                zH = tk9Var.h(zj9Var);
                if (zH) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        y();
        if (zH) {
            this.v = zj9Var;
        }
        return zH;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f.get(i);
    }

    public final zj9 h(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.t;
        arrayList.clear();
        i(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (zj9) arrayList.get(0);
        }
        boolean zO = o();
        for (int i2 = 0; i2 < size; i2++) {
            zj9 zj9Var = (zj9) arrayList.get(i2);
            char c = zO ? zj9Var.j : zj9Var.h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zO && c == '\b' && i == 67))) {
                return zj9Var;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.x) {
            return true;
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((zj9) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i(ArrayList arrayList, int i, KeyEvent keyEvent) {
        char c;
        int i2;
        boolean zO = o();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                zj9 zj9Var = (zj9) arrayList2.get(i3);
                if (zj9Var.hasSubMenu()) {
                    zj9Var.o.i(arrayList, i, keyEvent);
                }
                if (zO) {
                    c = zj9Var.j;
                    i2 = zj9Var.k;
                } else {
                    c = zj9Var.h;
                    i2 = zj9Var.i;
                }
                if ((modifiers & 69647) == (i2 & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zO && c == '\b' && i == 67)) && zj9Var.isEnabled()) {
                        arrayList.add(zj9Var);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return h(i, keyEvent) != null;
    }

    public final void j() {
        ArrayList arrayListM = m();
        if (this.k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
            boolean zD = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                tk9 tk9Var = (tk9) weakReference.get();
                if (tk9Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zD |= tk9Var.d();
                }
            }
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = this.j;
            if (zD) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM.size();
                for (int i = 0; i < size; i++) {
                    zj9 zj9Var = (zj9) arrayListM.get(i);
                    if ((zj9Var.x & 32) == 32) {
                        arrayList.add(zj9Var);
                    } else {
                        arrayList2.add(zj9Var);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m());
            }
            this.k = false;
        }
    }

    public String k() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList m() {
        boolean z = this.h;
        ArrayList arrayList = this.g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            zj9 zj9Var = (zj9) arrayList2.get(i);
            if (zj9Var.isVisible()) {
                arrayList.add(zj9Var);
            }
        }
        this.h = false;
        this.k = true;
        return arrayList;
    }

    public boolean n() {
        return this.w;
    }

    public boolean o() {
        return this.c;
    }

    public boolean p() {
        return this.d;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return r(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        zj9 zj9VarH = h(i, keyEvent);
        boolean zR = zj9VarH != null ? r(zj9VarH, null, i2) : false;
        if ((i2 & 2) != 0) {
            d(true);
        }
        return zR;
    }

    public final void q(boolean z) {
        if (this.p) {
            this.q = true;
            if (z) {
                this.r = true;
                return;
            }
            return;
        }
        if (z) {
            this.h = true;
            this.k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        z();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            tk9 tk9Var = (tk9) weakReference.get();
            if (tk9Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                tk9Var.i();
            }
        }
        y();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00a4 A[SYNTHETIC] */
    public final boolean r(MenuItem menuItem, tk9 tk9Var, int i) {
        ak9 ak9Var;
        boolean zExpandActionView;
        ak9 ak9Var2;
        boolean z;
        qdg qdgVar;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        tk9 tk9Var2;
        zj9 zj9Var = (zj9) menuItem;
        boolean zC = false;
        if (zj9Var == null || !zj9Var.isEnabled()) {
            return false;
        }
        uj9 uj9Var = zj9Var.n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = zj9Var.p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(zj9Var)) && !uj9Var.f(uj9Var, zj9Var)) {
            Intent intent = zj9Var.g;
            if (intent != null) {
                try {
                    uj9Var.a.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    ak9Var = zj9Var.A;
                    if (ak9Var == null) {
                    }
                    zExpandActionView = false;
                    ak9Var2 = zj9Var.A;
                    if (ak9Var2 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (zj9Var.e()) {
                        zExpandActionView |= zj9Var.expandActionView();
                        if (zExpandActionView) {
                            d(true);
                        }
                    } else if (zj9Var.hasSubMenu()) {
                        if ((i & 4) == 0) {
                            d(false);
                        }
                        if (!zj9Var.hasSubMenu()) {
                            qdg qdgVar2 = new qdg(this.a, this, zj9Var);
                            zj9Var.o = qdgVar2;
                            qdgVar2.setHeaderTitle(zj9Var.e);
                        }
                        qdgVar = zj9Var.o;
                        if (z) {
                            ak9Var2.b.onPrepareSubMenu(qdgVar);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (tk9Var != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                tk9Var2 = (tk9) weakReference.get();
                                if (tk9Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zC) {
                                    zC = tk9Var2.c(qdgVar);
                                }
                            }
                        }
                        zExpandActionView |= zC;
                        if (!zExpandActionView) {
                            d(true);
                        }
                    } else {
                        if ((i & 4) == 0) {
                            d(false);
                        }
                        if (!zj9Var.hasSubMenu()) {
                            qdg qdgVar3 = new qdg(this.a, this, zj9Var);
                            zj9Var.o = qdgVar3;
                            qdgVar3.setHeaderTitle(zj9Var.e);
                        }
                        qdgVar = zj9Var.o;
                        if (z) {
                            ak9Var2.b.onPrepareSubMenu(qdgVar);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zC = tk9Var != null ? tk9Var.c(qdgVar) : false;
                            while (r8.hasNext()) {
                                tk9Var2 = (tk9) weakReference.get();
                                if (tk9Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zC) {
                                    zC = tk9Var2.c(qdgVar);
                                }
                            }
                        }
                        zExpandActionView |= zC;
                        if (!zExpandActionView) {
                            d(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                ak9Var = zj9Var.A;
                if (ak9Var == null && ak9Var.b.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        ak9Var2 = zj9Var.A;
        if (ak9Var2 == null && ak9Var2.b.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (zj9Var.e()) {
            zExpandActionView |= zj9Var.expandActionView();
            if (zExpandActionView) {
                d(true);
            }
        } else if (zj9Var.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                d(false);
            }
            if (!zj9Var.hasSubMenu()) {
                qdg qdgVar4 = new qdg(this.a, this, zj9Var);
                zj9Var.o = qdgVar4;
                qdgVar4.setHeaderTitle(zj9Var.e);
            }
            qdgVar = zj9Var.o;
            if (z) {
                ak9Var2.b.onPrepareSubMenu(qdgVar);
            }
            copyOnWriteArrayList = this.u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (tk9Var != null) {
                }
                while (r8.hasNext()) {
                    tk9Var2 = (tk9) weakReference.get();
                    if (tk9Var2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zC) {
                        zC = tk9Var2.c(qdgVar);
                    }
                }
            }
            zExpandActionView |= zC;
            if (!zExpandActionView) {
                d(true);
            }
        } else if ((i & 1) == 0) {
            d(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((zj9) arrayList.get(i3)).b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((zj9) arrayList.get(i3)).b != i) {
                    break;
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    arrayList.remove(i3);
                }
                i2 = i4;
            }
            q(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((zj9) arrayList.get(i2)).a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i2);
        q(true);
    }

    public final void s(tk9 tk9Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            tk9 tk9Var2 = (tk9) weakReference.get();
            if (tk9Var2 == null || tk9Var2 == tk9Var) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zj9 zj9Var = (zj9) arrayList.get(i2);
            if (zj9Var.b == i) {
                zj9Var.x = (zj9Var.x & (-5)) | (z2 ? 4 : 0);
                zj9Var.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.w = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zj9 zj9Var = (zj9) arrayList.get(i2);
            if (zj9Var.b == i) {
                zj9Var.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            zj9 zj9Var = (zj9) arrayList.get(i2);
            if (zj9Var.b == i) {
                int i3 = zj9Var.x;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                zj9Var.x = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            q(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        q(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    public final void t(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(k());
            int size = this.f.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (actionView != null && actionView.getId() != -1) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((qdg) item.getSubMenu()).t(bundle);
                }
            }
            int i2 = bundle.getInt("android:menu:expandedactionview");
            if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
                return;
            }
            menuItemFindItem.expandActionView();
        }
    }

    public final void u(Bundle bundle) {
        int size = this.f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((qdg) item.getSubMenu()).u(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(k(), sparseArray);
        }
    }

    public void v(sj9 sj9Var) {
        this.e = sj9Var;
    }

    public final void w(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.o = view;
            this.m = null;
            this.n = null;
        } else {
            if (i > 0) {
                this.m = this.b.getText(i);
            } else if (charSequence != null) {
                this.m = charSequence;
            }
            if (i2 > 0) {
                this.n = this.a.getDrawable(i2);
            } else if (drawable != null) {
                this.n = drawable;
            }
            this.o = null;
        }
        q(false);
    }

    public final void x(boolean z) {
        this.x = z;
    }

    public final void y() {
        this.p = false;
        if (this.q) {
            this.q = false;
            q(this.r);
        }
    }

    public final void z() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.q = false;
        this.r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.b.getString(i4));
    }

    public uj9 l() {
        return this;
    }
}
