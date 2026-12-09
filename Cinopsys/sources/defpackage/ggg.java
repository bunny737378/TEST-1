package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class ggg extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public ggg(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        XmlResourceParser xmlResourceParser2;
        ColorStateList colorStateList;
        int resourceId;
        fgg fggVar = new fgg(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = fggVar.a;
            if (eventType != i) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z2 && name2.equals(str)) {
                        xmlResourceParser2 = xmlResourceParser;
                        z2 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            fggVar.b = 0;
                            fggVar.c = 0;
                            fggVar.d = 0;
                            fggVar.e = 0;
                            fggVar.f = true;
                            fggVar.g = true;
                        } else if (name2.equals("item")) {
                            if (!fggVar.h) {
                                ak9 ak9Var = fggVar.z;
                                if (ak9Var == null || !ak9Var.b.hasSubMenu()) {
                                    fggVar.h = true;
                                    fggVar.b(menu2.add(fggVar.b, fggVar.i, fggVar.j, fggVar.k));
                                } else {
                                    fggVar.h = true;
                                    fggVar.b(menu2.addSubMenu(fggVar.b, fggVar.i, fggVar.j, fggVar.k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlResourceParser2 = xmlResourceParser;
                            z = true;
                        }
                        xmlResourceParser2 = xmlResourceParser;
                    }
                } else {
                    xmlResourceParser2 = xmlResourceParser;
                }
            } else if (z2) {
                xmlResourceParser2 = xmlResourceParser;
            } else {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                Context context = this.c;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ppc.p);
                    fggVar.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    fggVar.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    fggVar.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    fggVar.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    fggVar.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    fggVar.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ppc.q);
                    fggVar.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                    fggVar.j = (typedArrayObtainStyledAttributes2.getInt(5, fggVar.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, fggVar.d) & 65535);
                    fggVar.k = typedArrayObtainStyledAttributes2.getText(7);
                    fggVar.l = typedArrayObtainStyledAttributes2.getText(8);
                    fggVar.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                    String string = typedArrayObtainStyledAttributes2.getString(9);
                    fggVar.n = string == null ? (char) 0 : string.charAt(0);
                    fggVar.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                    String string2 = typedArrayObtainStyledAttributes2.getString(10);
                    fggVar.p = string2 == null ? (char) 0 : string2.charAt(0);
                    fggVar.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                    if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                        fggVar.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                    } else {
                        fggVar.r = fggVar.e;
                    }
                    fggVar.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                    fggVar.t = typedArrayObtainStyledAttributes2.getBoolean(4, fggVar.f);
                    fggVar.u = typedArrayObtainStyledAttributes2.getBoolean(1, fggVar.g);
                    fggVar.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                    fggVar.y = typedArrayObtainStyledAttributes2.getString(12);
                    fggVar.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                    fggVar.x = typedArrayObtainStyledAttributes2.getString(15);
                    String string3 = typedArrayObtainStyledAttributes2.getString(14);
                    boolean z3 = string3 != null;
                    if (z3 && fggVar.w == 0 && fggVar.x == null) {
                        fggVar.z = (ak9) fggVar.a(string3, f, this.b);
                    } else {
                        if (z3) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        fggVar.z = null;
                    }
                    fggVar.A = typedArrayObtainStyledAttributes2.getText(17);
                    fggVar.B = typedArrayObtainStyledAttributes2.getText(22);
                    if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                        fggVar.D = zh4.b(typedArrayObtainStyledAttributes2.getInt(19, -1), fggVar.D);
                    } else {
                        fggVar.D = null;
                    }
                    if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                        if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = rpe.N(context, resourceId)) == null) {
                            colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                        }
                        fggVar.C = colorStateList;
                    } else {
                        fggVar.C = null;
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    fggVar.h = false;
                } else if (name3.equals("menu")) {
                    fggVar.h = true;
                    SubMenu subMenuAddSubMenu = menu2.addSubMenu(fggVar.b, fggVar.i, fggVar.j, fggVar.k);
                    fggVar.b(subMenuAddSubMenu.getItem());
                    xmlResourceParser2 = xmlResourceParser;
                    b(xmlResourceParser2, attributeSet, subMenuAddSubMenu);
                } else {
                    xmlResourceParser2 = xmlResourceParser;
                    str = name3;
                    z2 = true;
                }
                xmlResourceParser2 = xmlResourceParser;
            }
            eventType = xmlResourceParser2.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof uj9)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof uj9) {
                    uj9 uj9Var = (uj9) menu;
                    if (!uj9Var.p) {
                        uj9Var.z();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((uj9) menu).y();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((uj9) menu).y();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
