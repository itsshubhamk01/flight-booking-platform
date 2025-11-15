import React from 'react';
import { useNavigate } from 'react-router-dom';
import {
  Container,
  Typography,
  Button,
  Box,
  Grid,
  Card,
  CardContent,
  CardActions,
} from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';
import FlightIcon from '@mui/icons-material/Flight';
import PaymentIcon from '@mui/icons-material/Payment';
import SecurityIcon from '@mui/icons-material/Security';

const Home = () => {
  const navigate = useNavigate();

  const features = [
    {
      icon: <SearchIcon sx={{ fontSize: 60 }} />,
      title: 'Search Flights',
      description: 'Find the best flights with our advanced search engine',
    },
    {
      icon: <FlightIcon sx={{ fontSize: 60 }} />,
      title: 'Easy Booking',
      description: 'Book your flights in just a few simple steps',
    },
    {
      icon: <PaymentIcon sx={{ fontSize: 60 }} />,
      title: 'Secure Payment',
      description: 'Safe and secure payment processing',
    },
    {
      icon: <SecurityIcon sx={{ fontSize: 60 }} />,
      title: 'Reliable Service',
      description: 'Built with microservices for scalability and performance',
    },
  ];

  return (
    <Box>
      <Box
        sx={{
          background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
          color: 'white',
          py: 10,
          textAlign: 'center',
        }}
      >
        <Container maxWidth="md">
          <Typography variant="h2" component="h1" gutterBottom fontWeight="bold">
            Welcome to Flight Booking Platform
          </Typography>
          <Typography variant="h5" sx={{ mb: 4, opacity: 0.9 }}>
            Book your flights easily with our modern platform
          </Typography>
          <Button
            variant="contained"
            size="large"
            sx={{ mt: 2, px: 4, py: 1.5 }}
            onClick={() => navigate('/search')}
          >
            Search Flights
          </Button>
        </Container>
      </Box>

      <Container maxWidth="lg" sx={{ py: 8 }}>
        <Typography variant="h4" component="h2" textAlign="center" gutterBottom mb={6}>
          Features
        </Typography>
        <Grid container spacing={4}>
          {features.map((feature, index) => (
            <Grid item xs={12} sm={6} md={3} key={index}>
              <Card sx={{ height: '100%', textAlign: 'center', p: 2 }}>
                <CardContent>
                  <Box sx={{ color: 'primary.main', mb: 2 }}>
                    {feature.icon}
                  </Box>
                  <Typography variant="h6" gutterBottom>
                    {feature.title}
                  </Typography>
                  <Typography variant="body2" color="text.secondary">
                    {feature.description}
                  </Typography>
                </CardContent>
              </Card>
            </Grid>
          ))}
        </Grid>
      </Container>
    </Box>
  );
};

export default Home;

