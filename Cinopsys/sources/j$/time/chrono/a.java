package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.DayOfWeek;
import j$.time.temporal.ChronoField;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalUnit;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements Chronology {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final Locale c = new Locale("ja", "JP", "JP");

    public static boolean B() {
        if (a.get("ISO") != null) {
            return false;
        }
        l lVar = l.m;
        O(lVar, lVar.getId());
        s sVar = s.d;
        O(sVar, sVar.getId());
        x xVar = x.d;
        O(xVar, xVar.getId());
        d0 d0Var = d0.d;
        O(d0Var, d0Var.getId());
        try {
            for (a aVar : Arrays.asList(new a[0])) {
                if (!aVar.getId().equals("ISO")) {
                    O(aVar, aVar.getId());
                }
            }
            p pVar = p.d;
            O(pVar, pVar.getId());
            return true;
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static Chronology H(String str) {
        Objects.requireNonNull(str, "id");
        do {
            Chronology chronology = (Chronology) a.get(str);
            if (chronology == null) {
                chronology = (Chronology) b.get(str);
            }
            if (chronology != null) {
                return chronology;
            }
        } while (B());
        for (Chronology chronology2 : ServiceLoader.load(Chronology.class)) {
            if (str.equals(chronology2.getId()) || str.equals(chronology2.u())) {
                return chronology2;
            }
        }
        j$.time.h.a("Unknown chronology: ".concat(str));
        return null;
    }

    public static Chronology O(a aVar, String str) {
        String strU;
        Chronology chronology = (Chronology) a.putIfAbsent(str, aVar);
        if (chronology == null && (strU = aVar.u()) != null) {
            b.putIfAbsent(strU, aVar);
        }
        return chronology;
    }

    public static ChronoLocalDate U(ChronoLocalDate chronoLocalDate, long j, long j2, long j3) {
        long j4;
        ChronoLocalDate chronoLocalDateB = chronoLocalDate.b(j, (TemporalUnit) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        ChronoLocalDate chronoLocalDateB2 = chronoLocalDateB.b(j2, (TemporalUnit) chronoUnit);
        if (j3 <= 7) {
            if (j3 < 1) {
                chronoLocalDateB2 = chronoLocalDateB2.b(Math.subtractExact(j3, 7L) / 7, (TemporalUnit) chronoUnit);
                j4 = (j3 + 6) % 7;
            }
            return chronoLocalDateB2.l(new j$.time.temporal.l(DayOfWeek.of((int) j3).getValue(), (byte) 0));
        }
        long j5 = j3 - 1;
        chronoLocalDateB2 = chronoLocalDateB2.b(j5 / 7, (TemporalUnit) chronoUnit);
        j4 = j5 % 7;
        j3 = j4 + 1;
        return chronoLocalDateB2.l(new j$.time.temporal.l(DayOfWeek.of((int) j3).getValue(), (byte) 0));
    }

    public static Chronology ofLocale(Locale locale) {
        Objects.requireNonNull(locale, "locale");
        String unicodeLocaleType = locale.getUnicodeLocaleType("ca");
        if (unicodeLocaleType == null) {
            unicodeLocaleType = locale.equals(c) ? "japanese" : null;
        }
        if (unicodeLocaleType == null || "iso".equals(unicodeLocaleType) || "iso8601".equals(unicodeLocaleType)) {
            return p.d;
        }
        do {
            Chronology chronology = (Chronology) b.get(unicodeLocaleType);
            if (chronology != null) {
                return chronology;
            }
        } while (B());
        for (Chronology chronology2 : ServiceLoader.load(Chronology.class)) {
            if (unicodeLocaleType.equals(chronology2.u())) {
                return chronology2;
            }
        }
        j$.time.h.a("Unknown calendar system: ".concat(unicodeLocaleType));
        return null;
    }

    public static void s(Map map, ChronoField chronoField, long j) {
        Long l = (Long) map.get(chronoField);
        if (l == null || l.longValue() == j) {
            map.put(chronoField, Long.valueOf(j));
            return;
        }
        throw new DateTimeException("Conflict found: " + chronoField + " " + l + " differs from " + chronoField + " " + j);
    }

    @Override // j$.time.chrono.Chronology, java.lang.Comparable
    /* JADX INFO: renamed from: D */
    public final int compareTo(Chronology chronology) {
        return getId().compareTo(chronology.getId());
    }

    @Override // j$.time.chrono.Chronology
    public ChronoLocalDate R(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        if (map.containsKey(chronoField)) {
            return q(((Long) map.remove(chronoField)).longValue());
        }
        X(map, c0Var);
        ChronoLocalDate chronoLocalDateZ = Z(map, c0Var);
        if (chronoLocalDateZ != null) {
            return chronoLocalDateZ;
        }
        ChronoField chronoField2 = ChronoField.YEAR;
        if (map.containsKey(chronoField2)) {
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            byte b2 = 0;
            if (map.containsKey(chronoField3)) {
                if (map.containsKey(ChronoField.DAY_OF_MONTH)) {
                    return Y(map, c0Var);
                }
                ChronoField chronoField4 = ChronoField.ALIGNED_WEEK_OF_MONTH;
                if (map.containsKey(chronoField4)) {
                    ChronoField chronoField5 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                    if (map.containsKey(chronoField5)) {
                        int iA = z(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                        if (c0Var == j$.time.format.c0.LENIENT) {
                            long jSubtractExact = Math.subtractExact(((Long) map.remove(chronoField3)).longValue(), 1L);
                            return P(iA, 1, 1).b(jSubtractExact, (TemporalUnit) ChronoUnit.MONTHS).b(Math.subtractExact(((Long) map.remove(chronoField4)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).b(Math.subtractExact(((Long) map.remove(chronoField5)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                        }
                        int iA2 = z(chronoField3).a(((Long) map.remove(chronoField3)).longValue(), chronoField3);
                        ChronoLocalDate chronoLocalDateB = P(iA, iA2, 1).b((z(chronoField5).a(((Long) map.remove(chronoField5)).longValue(), chronoField5) - 1) + ((z(chronoField4).a(((Long) map.remove(chronoField4)).longValue(), chronoField4) - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
                        if (c0Var != j$.time.format.c0.STRICT || chronoLocalDateB.h(chronoField3) == iA2) {
                            return chronoLocalDateB;
                        }
                        j$.time.h.a("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                    ChronoField chronoField6 = ChronoField.DAY_OF_WEEK;
                    if (map.containsKey(chronoField6)) {
                        int iA3 = z(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                        if (c0Var == j$.time.format.c0.LENIENT) {
                            return U(P(iA3, 1, 1), Math.subtractExact(((Long) map.remove(chronoField3)).longValue(), 1L), Math.subtractExact(((Long) map.remove(chronoField4)).longValue(), 1L), Math.subtractExact(((Long) map.remove(chronoField6)).longValue(), 1L));
                        }
                        int iA4 = z(chronoField3).a(((Long) map.remove(chronoField3)).longValue(), chronoField3);
                        ChronoLocalDate chronoLocalDateL = P(iA3, iA4, 1).b((z(chronoField4).a(((Long) map.remove(chronoField4)).longValue(), chronoField4) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).l(new j$.time.temporal.l(DayOfWeek.of(z(chronoField6).a(((Long) map.remove(chronoField6)).longValue(), chronoField6)).getValue(), b2));
                        if (c0Var != j$.time.format.c0.STRICT || chronoLocalDateL.h(chronoField3) == iA4) {
                            return chronoLocalDateL;
                        }
                        j$.time.h.a("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                }
            }
            ChronoField chronoField7 = ChronoField.DAY_OF_YEAR;
            if (map.containsKey(chronoField7)) {
                int iA5 = z(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                if (c0Var != j$.time.format.c0.LENIENT) {
                    return w(iA5, z(chronoField7).a(((Long) map.remove(chronoField7)).longValue(), chronoField7));
                }
                return w(iA5, 1).b(Math.subtractExact(((Long) map.remove(chronoField7)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
            }
            ChronoField chronoField8 = ChronoField.ALIGNED_WEEK_OF_YEAR;
            if (map.containsKey(chronoField8)) {
                ChronoField chronoField9 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR;
                if (map.containsKey(chronoField9)) {
                    int iA6 = z(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                    if (c0Var == j$.time.format.c0.LENIENT) {
                        return w(iA6, 1).b(Math.subtractExact(((Long) map.remove(chronoField8)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).b(Math.subtractExact(((Long) map.remove(chronoField9)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                    }
                    ChronoLocalDate chronoLocalDateB2 = w(iA6, 1).b((z(chronoField9).a(((Long) map.remove(chronoField9)).longValue(), chronoField9) - 1) + ((z(chronoField8).a(((Long) map.remove(chronoField8)).longValue(), chronoField8) - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
                    if (c0Var != j$.time.format.c0.STRICT || chronoLocalDateB2.h(chronoField2) == iA6) {
                        return chronoLocalDateB2;
                    }
                    j$.time.h.a("Strict mode rejected resolved date as it is in a different year");
                    return null;
                }
                ChronoField chronoField10 = ChronoField.DAY_OF_WEEK;
                if (map.containsKey(chronoField10)) {
                    int iA7 = z(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                    if (c0Var == j$.time.format.c0.LENIENT) {
                        return U(w(iA7, 1), 0L, Math.subtractExact(((Long) map.remove(chronoField8)).longValue(), 1L), Math.subtractExact(((Long) map.remove(chronoField10)).longValue(), 1L));
                    }
                    ChronoLocalDate chronoLocalDateL2 = w(iA7, 1).b((z(chronoField8).a(((Long) map.remove(chronoField8)).longValue(), chronoField8) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).l(new j$.time.temporal.l(DayOfWeek.of(z(chronoField10).a(((Long) map.remove(chronoField10)).longValue(), chronoField10)).getValue(), b2));
                    if (c0Var != j$.time.format.c0.STRICT || chronoLocalDateL2.h(chronoField2) == iA7) {
                        return chronoLocalDateL2;
                    }
                    j$.time.h.a("Strict mode rejected resolved date as it is in a different year");
                    return null;
                }
            }
        }
        return null;
    }

    public void X(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(chronoField);
        if (l != null) {
            if (c0Var != j$.time.format.c0.LENIENT) {
                chronoField.X(l.longValue());
            }
            ChronoLocalDate chronoLocalDateA = L().a(1L, (TemporalField) ChronoField.DAY_OF_MONTH).a(l.longValue(), (TemporalField) chronoField);
            ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
            s(map, chronoField2, chronoLocalDateA.h(chronoField2));
            ChronoField chronoField3 = ChronoField.YEAR;
            s(map, chronoField3, chronoLocalDateA.h(chronoField3));
        }
    }

    public ChronoLocalDate Y(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.YEAR;
        int iA = z(chronoField).a(((Long) map.remove(chronoField)).longValue(), chronoField);
        if (c0Var == j$.time.format.c0.LENIENT) {
            long jSubtractExact = Math.subtractExact(((Long) map.remove(ChronoField.MONTH_OF_YEAR)).longValue(), 1L);
            return P(iA, 1, 1).b(jSubtractExact, (TemporalUnit) ChronoUnit.MONTHS).b(Math.subtractExact(((Long) map.remove(ChronoField.DAY_OF_MONTH)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
        }
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        int iA2 = z(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        int iA3 = z(chronoField3).a(((Long) map.remove(chronoField3)).longValue(), chronoField3);
        if (c0Var != j$.time.format.c0.SMART) {
            return P(iA, iA2, iA3);
        }
        try {
            return P(iA, iA2, iA3);
        } catch (DateTimeException unused) {
            return P(iA, iA2, 1).l(new j$.time.f((byte) 6));
        }
    }

    public ChronoLocalDate Z(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.YEAR_OF_ERA;
        Long l = (Long) map.remove(chronoField);
        if (l == null) {
            ChronoField chronoField2 = ChronoField.ERA;
            if (!map.containsKey(chronoField2)) {
                return null;
            }
            z(chronoField2).b(((Long) map.get(chronoField2)).longValue(), chronoField2);
            return null;
        }
        ChronoField chronoField3 = ChronoField.ERA;
        Long l2 = (Long) map.remove(chronoField3);
        int iA = c0Var != j$.time.format.c0.LENIENT ? z(chronoField).a(l.longValue(), chronoField) : Math.toIntExact(l.longValue());
        if (l2 != null) {
            s(map, ChronoField.YEAR, E(C(z(chronoField3).a(l2.longValue(), chronoField3)), iA));
            return null;
        }
        ChronoField chronoField4 = ChronoField.YEAR;
        if (map.containsKey(chronoField4)) {
            s(map, chronoField4, E(w(z(chronoField4).a(((Long) map.get(chronoField4)).longValue(), chronoField4), 1).N(), iA));
            return null;
        }
        if (c0Var == j$.time.format.c0.STRICT) {
            map.put(chronoField, l);
            return null;
        }
        List listA = A();
        if (listA.isEmpty()) {
            s(map, chronoField4, iA);
            return null;
        }
        s(map, chronoField4, E((j) listA.get(listA.size() - 1), iA));
        return null;
    }

    @Override // j$.time.chrono.Chronology
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && compareTo((a) obj) == 0;
    }

    @Override // j$.time.chrono.Chronology
    public final int hashCode() {
        return getClass().hashCode() ^ getId().hashCode();
    }

    @Override // j$.time.chrono.Chronology
    public final String toString() {
        return getId();
    }
}
