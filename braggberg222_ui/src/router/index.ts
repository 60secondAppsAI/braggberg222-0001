import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import MarketDatas from '../components/MarketDatas.vue';
import MarketDataDetail from '../components/MarketDataDetail.vue';
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Portfolios from '../components/Portfolios.vue';
import PortfolioDetail from '../components/PortfolioDetail.vue';
import Securitys from '../components/Securitys.vue';
import SecurityDetail from '../components/SecurityDetail.vue';
import Transactions from '../components/Transactions.vue';
import TransactionDetail from '../components/TransactionDetail.vue';
import Watchlists from '../components/Watchlists.vue';
import WatchlistDetail from '../components/WatchlistDetail.vue';
import Alerts from '../components/Alerts.vue';
import AlertDetail from '../components/AlertDetail.vue';
import NewsArticles from '../components/NewsArticles.vue';
import NewsArticleDetail from '../components/NewsArticleDetail.vue';
import AnalystReports from '../components/AnalystReports.vue';
import AnalystReportDetail from '../components/AnalystReportDetail.vue';
import Comments from '../components/Comments.vue';
import CommentDetail from '../components/CommentDetail.vue';
import MarketIndexs from '../components/MarketIndexs.vue';
import MarketIndexDetail from '../components/MarketIndexDetail.vue';
import Exchanges from '../components/Exchanges.vue';
import ExchangeDetail from '../components/ExchangeDetail.vue';
import EconomyIndicators from '../components/EconomyIndicators.vue';
import EconomyIndicatorDetail from '../components/EconomyIndicatorDetail.vue';
import Currencys from '../components/Currencys.vue';
import CurrencyDetail from '../components/CurrencyDetail.vue';
import Trades from '../components/Trades.vue';
import TradeDetail from '../components/TradeDetail.vue';
import Events from '../components/Events.vue';
import EventDetail from '../components/EventDetail.vue';
import Contacts from '../components/Contacts.vue';
import ContactDetail from '../components/ContactDetail.vue';
import Feedbacks from '../components/Feedbacks.vue';
import FeedbackDetail from '../components/FeedbackDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/marketDatas',
    name: 'MarketDatas',
    component: MarketDatas
  },
  {
    path: '/marketData/:id',
    name: 'MarketDataDetail',
    component: MarketDataDetail,
    props: true
  },
  {
    path: '/users',
    name: 'Users',
    component: Users
  },
  {
    path: '/user/:id',
    name: 'UserDetail',
    component: UserDetail,
    props: true
  },
  {
    path: '/portfolios',
    name: 'Portfolios',
    component: Portfolios
  },
  {
    path: '/portfolio/:id',
    name: 'PortfolioDetail',
    component: PortfolioDetail,
    props: true
  },
  {
    path: '/securitys',
    name: 'Securitys',
    component: Securitys
  },
  {
    path: '/security/:id',
    name: 'SecurityDetail',
    component: SecurityDetail,
    props: true
  },
  {
    path: '/transactions',
    name: 'Transactions',
    component: Transactions
  },
  {
    path: '/transaction/:id',
    name: 'TransactionDetail',
    component: TransactionDetail,
    props: true
  },
  {
    path: '/watchlists',
    name: 'Watchlists',
    component: Watchlists
  },
  {
    path: '/watchlist/:id',
    name: 'WatchlistDetail',
    component: WatchlistDetail,
    props: true
  },
  {
    path: '/alerts',
    name: 'Alerts',
    component: Alerts
  },
  {
    path: '/alert/:id',
    name: 'AlertDetail',
    component: AlertDetail,
    props: true
  },
  {
    path: '/newsArticles',
    name: 'NewsArticles',
    component: NewsArticles
  },
  {
    path: '/newsArticle/:id',
    name: 'NewsArticleDetail',
    component: NewsArticleDetail,
    props: true
  },
  {
    path: '/analystReports',
    name: 'AnalystReports',
    component: AnalystReports
  },
  {
    path: '/analystReport/:id',
    name: 'AnalystReportDetail',
    component: AnalystReportDetail,
    props: true
  },
  {
    path: '/comments',
    name: 'Comments',
    component: Comments
  },
  {
    path: '/comment/:id',
    name: 'CommentDetail',
    component: CommentDetail,
    props: true
  },
  {
    path: '/marketIndexs',
    name: 'MarketIndexs',
    component: MarketIndexs
  },
  {
    path: '/marketIndex/:id',
    name: 'MarketIndexDetail',
    component: MarketIndexDetail,
    props: true
  },
  {
    path: '/exchanges',
    name: 'Exchanges',
    component: Exchanges
  },
  {
    path: '/exchange/:id',
    name: 'ExchangeDetail',
    component: ExchangeDetail,
    props: true
  },
  {
    path: '/economyIndicators',
    name: 'EconomyIndicators',
    component: EconomyIndicators
  },
  {
    path: '/economyIndicator/:id',
    name: 'EconomyIndicatorDetail',
    component: EconomyIndicatorDetail,
    props: true
  },
  {
    path: '/currencys',
    name: 'Currencys',
    component: Currencys
  },
  {
    path: '/currency/:id',
    name: 'CurrencyDetail',
    component: CurrencyDetail,
    props: true
  },
  {
    path: '/trades',
    name: 'Trades',
    component: Trades
  },
  {
    path: '/trade/:id',
    name: 'TradeDetail',
    component: TradeDetail,
    props: true
  },
  {
    path: '/events',
    name: 'Events',
    component: Events
  },
  {
    path: '/event/:id',
    name: 'EventDetail',
    component: EventDetail,
    props: true
  },
  {
    path: '/contacts',
    name: 'Contacts',
    component: Contacts
  },
  {
    path: '/contact/:id',
    name: 'ContactDetail',
    component: ContactDetail,
    props: true
  },
  {
    path: '/feedbacks',
    name: 'Feedbacks',
    component: Feedbacks
  },
  {
    path: '/feedback/:id',
    name: 'FeedbackDetail',
    component: FeedbackDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
