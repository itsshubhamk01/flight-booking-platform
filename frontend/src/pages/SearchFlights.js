import React, { useState } from 'react';
import {
  Container,
  Paper,
  TextField,
  Button,
  Typography,
  Box,
  Grid,
  Card,
  CardContent,
  CardActions,
  Alert,
  CircularProgress,
} from '@mui/material';
import { format } from 'date-fns';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import { useContext } from 'react';
import { AuthContext } from '../context/AuthContext';

const SearchFlights = () => {
  const [searchData, setSearchData] = useState({
    origin: '',
    destination: '',
    departureDate: format(new Date(), 'yyyy-MM-dd'),
    passengers: 1,
  });
  const [flights, setFlights] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const { user } = useContext(AuthContext);
  const navigate = useNavigate();

  const handleChange = (e) => {
    setSearchData({
      ...searchData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSearch = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');
    try {
      const response = await axios.get('/api/search/flights', {
        params: {
          origin: searchData.origin,
          destination: searchData.destination,
          departureDate: searchData.departureDate,
          passengers: searchData.passengers,
        },
      });
      setFlights(response.data);
    } catch (err) {
      setError('Failed to search flights. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  const handleBook = (flightId) => {
    if (!user) {
      navigate('/login');
      return;
    }
    navigate(`/book-flight/${flightId}`);
  };

  return (
    <Container maxWidth="lg" sx={{ mt: 4, mb: 4 }}>
      <Paper elevation={3} sx={{ p: 4, mb: 4 }}>
        <Typography variant="h4" component="h1" gutterBottom>
          Search Flights
        </Typography>
        <Box component="form" onSubmit={handleSearch} sx={{ mt: 3 }}>
          <Grid container spacing={2}>
            <Grid item xs={12} sm={6} md={3}>
              <TextField
                fullWidth
                label="Origin"
                name="origin"
                value={searchData.origin}
                onChange={handleChange}
                required
              />
            </Grid>
            <Grid item xs={12} sm={6} md={3}>
              <TextField
                fullWidth
                label="Destination"
                name="destination"
                value={searchData.destination}
                onChange={handleChange}
                required
              />
            </Grid>
            <Grid item xs={12} sm={6} md={3}>
              <TextField
                fullWidth
                label="Departure Date"
                name="departureDate"
                type="date"
                value={searchData.departureDate}
                onChange={handleChange}
                InputLabelProps={{ shrink: true }}
                required
              />
            </Grid>
            <Grid item xs={12} sm={6} md={3}>
              <TextField
                fullWidth
                label="Passengers"
                name="passengers"
                type="number"
                value={searchData.passengers}
                onChange={handleChange}
                inputProps={{ min: 1 }}
                required
              />
            </Grid>
          </Grid>
          <Button
            type="submit"
            variant="contained"
            size="large"
            fullWidth
            sx={{ mt: 3 }}
            disabled={loading}
          >
            {loading ? <CircularProgress size={24} /> : 'Search Flights'}
          </Button>
        </Box>
      </Paper>

      {error && (
        <Alert severity="error" sx={{ mb: 2 }}>
          {error}
        </Alert>
      )}

      {flights.length > 0 && (
        <Box>
          <Typography variant="h5" gutterBottom>
            Available Flights
          </Typography>
          <Grid container spacing={3}>
            {flights.map((flight) => (
              <Grid item xs={12} key={flight.id}>
                <Card>
                  <CardContent>
                    <Grid container spacing={2}>
                      <Grid item xs={12} sm={4}>
                        <Typography variant="h6">{flight.airline}</Typography>
                        <Typography variant="body2" color="text.secondary">
                          {flight.flightNumber}
                        </Typography>
                      </Grid>
                      <Grid item xs={12} sm={4}>
                        <Typography variant="body1">
                          {flight.origin} → {flight.destination}
                        </Typography>
                        <Typography variant="body2" color="text.secondary">
                          {format(new Date(flight.departureTime), 'MMM dd, yyyy HH:mm')} -{' '}
                          {format(new Date(flight.arrivalTime), 'HH:mm')}
                        </Typography>
                      </Grid>
                      <Grid item xs={12} sm={4}>
                        <Typography variant="h6" color="primary">
                          ${flight.price.toFixed(2)}
                        </Typography>
                        <Typography variant="body2" color="text.secondary">
                          {flight.availableSeats} seats available
                        </Typography>
                      </Grid>
                    </Grid>
                  </CardContent>
                  <CardActions>
                    <Button
                      size="small"
                      variant="contained"
                      onClick={() => handleBook(flight.id)}
                    >
                      Book Now
                    </Button>
                  </CardActions>
                </Card>
              </Grid>
            ))}
          </Grid>
        </Box>
      )}
    </Container>
  );
};

export default SearchFlights;

