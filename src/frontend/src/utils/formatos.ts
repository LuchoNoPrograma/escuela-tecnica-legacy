import moment from 'moment';

export function formatoFechaMesLiteral(date: moment.MomentInput) {
  return moment(date).format('LL'); // Configura el locale a español y formatea
}
